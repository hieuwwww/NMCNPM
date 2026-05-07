package statistic.model;

public class User {

    private String userId;
    private String username;
    private String password;
    private String fullname;

    public User(String userId, String username, String password, String fullname) {
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.fullname = fullname;
    }

    public String getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getFullname() {
        return fullname;
    }
}
