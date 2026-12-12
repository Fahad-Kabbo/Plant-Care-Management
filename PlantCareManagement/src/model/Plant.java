package model;

public abstract class Plant {

    private String plantId;
    private String name;
    private String location;
    private int waterEveryDays;

    public Plant(String plantId, String name, String location, int waterEveryDays) {
        this.plantId = plantId;
        this.name = name;
        this.location = location;
        this.waterEveryDays = waterEveryDays;
    }

    public String getPlantId() {
        return plantId;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public int getWaterEveryDays() {
        return waterEveryDays;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setWaterEveryDays(int waterEveryDays) {
        this.waterEveryDays = waterEveryDays;
    }

    public abstract String getType();

    public abstract String getSpecialInfo();

    public abstract void setSpecialInfo(String info);

    public abstract void displayDetails();
}