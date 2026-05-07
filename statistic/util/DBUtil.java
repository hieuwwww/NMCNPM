package statistic.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLClassLoader;
import java.sql.Connection;
import java.sql.Driver;
import java.sql.SQLException;
import java.util.Properties;

public class DBUtil {

    private static String url;
    private static String user;
    private static String password;
    private static Driver jdbcDriver;

    static {
        try (InputStream in = openConfigStream()) {
            if (in == null) {
                throw new IllegalStateException("Cannot find db.properties");
            }
            Properties p = new Properties();
            p.load(in);
            url = p.getProperty("db.url");
            user = p.getProperty("db.user");
            password = p.getProperty("db.password");
            String driver = p.getProperty("db.driver", "com.mysql.cj.jdbc.Driver");
            Driver loadedDriver = tryLoadDriver(driver);
            if (loadedDriver == null) {
                throw new ClassNotFoundException(driver);
            }
            jdbcDriver = loadedDriver;
        } catch (IOException | ClassNotFoundException ex) {
            System.err.println("Failed to initialize DBUtil: " + ex.getMessage());
        }
    }

    private static InputStream openConfigStream() {
        InputStream in = DBUtil.class.getClassLoader().getResourceAsStream("db.properties");
        if (in != null) {
            return in;
        }

        File[] candidates = {
            new File("db.properties"),
            new File("statistic/db.properties")
        };

        for (File candidate : candidates) {
            if (candidate.exists()) {
                try {
                    return new FileInputStream(candidate);
                } catch (IOException ex) {
                    System.err.println("Failed to open DB config: " + candidate.getPath() + " - " + ex.getMessage());
                }
            }
        }

        return null;
    }

    private static Driver tryLoadDriver(String driverClassName) {
        Driver driver = tryLoadDriverFromClasspath(driverClassName);
        if (driver != null) {
            return driver;
        }

        String[] jarCandidates = {
            System.getProperty("user.home") + "\\.m2\\repository\\com\\mysql\\mysql-connector-j\\9.1.0\\mysql-connector-j-9.1.0.jar",
            System.getProperty("user.home") + "\\.m2\\repository\\com\\mysql\\mysql-connector-j\\8.1.0\\mysql-connector-j-8.1.0.jar",
            System.getProperty("user.home") + "\\.m2\\repository\\com\\mysql\\mysql-connector-j\\8.0.33\\mysql-connector-j-8.0.33.jar",
            System.getProperty("user.home") + "\\.gradle\\caches\\modules-2\\files-2.1\\mysql\\mysql-connector-java\\8.0.28\\33678b1729d4f832b9e4bcb2d5bbd67940920a7a\\mysql-connector-java-8.0.28.jar",
            System.getProperty("user.home") + "\\.gradle\\caches\\modules-2\\files-2.1\\mysql\\mysql-connector-java\\5.1.49\\cf76d2e4c9c3782a85c15c87bec5772b34ffd0e5\\mysql-connector-java-5.1.49.jar"
        };

        for (String jarPath : jarCandidates) {
            File jarFile = new File(jarPath);
            if (!jarFile.exists()) {
                continue;
            }

            try {
                URLClassLoader loader = new URLClassLoader(new URL[]{jarFile.toURI().toURL()}, DBUtil.class.getClassLoader());
                Class<?> driverClass = Class.forName(driverClassName, true, loader);
                Constructor<?> ctor = driverClass.getDeclaredConstructor();
                Object instance = ctor.newInstance();
                return (Driver) instance;
            } catch (MalformedURLException ex) {
                System.err.println("Invalid JDBC driver jar URL: " + ex.getMessage());
            } catch (ReflectiveOperationException ex) {
                System.err.println("Failed to instantiate JDBC driver from " + jarPath + ": " + ex.getMessage());
            }
        }

        return null;
    }

    private static Driver tryLoadDriverFromClasspath(String driverClassName) {
        try {
            Class<?> driverClass = Class.forName(driverClassName);
            return (Driver) driverClass.getDeclaredConstructor().newInstance();
        } catch (ClassNotFoundException ex) {
            return null;
        } catch (ReflectiveOperationException ex) {
            System.err.println("Failed to instantiate JDBC driver from classpath: " + ex.getMessage());
            return null;
        }
    }

    public static Connection getConnection() throws SQLException {
        if (url == null) {
            throw new SQLException("Database URL is not configured. Check db.properties.");
        }
        if (jdbcDriver != null) {
            Properties props = new Properties();
            if (user != null) {
                props.setProperty("user", user);
            }
            if (password != null) {
                props.setProperty("password", password);
            }
            Connection conn = jdbcDriver.connect(url, props);
            if (conn != null) {
                return conn;
            }
        }
        throw new SQLException("No suitable JDBC driver found for " + url);
    }
}
