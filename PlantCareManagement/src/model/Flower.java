package model;

public class Flower extends Plant {

    private String color;

    public Flower(String plantId, String name, String location,
                  int waterEveryDays, String color) {
        super(plantId, name, location, waterEveryDays);
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public String getType() {
        return "Flower";
    }

    @Override
    public String getSpecialInfo() {
        return "Color: " + color;
    }

    @Override
    public void setSpecialInfo(String info) {
        this.color = info;
    }

    @Override
    public void displayDetails() {
        System.out.println("Flower ID: " + getPlantId());
        System.out.println("Name: " + getName());
        System.out.println("Location: " + getLocation());
        System.out.println("Water Every: " + getWaterEveryDays() + " days");
        System.out.println("Color: " + color);
    }
}