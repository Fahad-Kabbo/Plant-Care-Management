package model;

public class Tree extends Plant {

    private double heightFeet;

    public Tree(String plantId, String name, String location,
                int waterEveryDays, double heightFeet) {
        super(plantId, name, location, waterEveryDays);
        this.heightFeet = heightFeet;
    }

    public double getHeightFeet() {
        return heightFeet;
    }

    public void setHeightFeet(double heightFeet) {
        this.heightFeet = heightFeet;
    }

    @Override
    public String getType() {
        return "Tree";
    }

    @Override
    public String getSpecialInfo() {
        return "Height: " + heightFeet + " ft";
    }

    @Override
    public void setSpecialInfo(String info) {
        this.heightFeet = Double.parseDouble(info);
    }

    @Override
    public void displayDetails() {
        System.out.println("Tree ID: " + getPlantId());
        System.out.println("Name: " + getName());
        System.out.println("Location: " + getLocation());
        System.out.println("Water Every: " + getWaterEveryDays() + " days");
        System.out.println("Height: " + heightFeet + " ft");
    }
}