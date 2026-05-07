package statistic.model;

public class Combo {

    private String comboId;
    private String name;
    private String description;
    private int comboPrice;

    public Combo(String comboId, String name, String description, int comboPrice) {
        this.comboId = comboId;
        this.name = name;
        this.description = description;
        this.comboPrice = comboPrice;
    }

    public String getComboId() {
        return comboId;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public int getComboPrice() {
        return comboPrice;
    }
}
