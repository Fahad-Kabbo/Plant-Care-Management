package service;

import java.util.ArrayList;
import model.Plant;

public class PlantService {

    private ArrayList<Plant> plants = new ArrayList<>();

    public boolean addPlant(Plant plant) {
        if (searchPlant(plant.getPlantId()) != null) {
            return false;
        }
        plants.add(plant);
        return true;
    }

    public ArrayList<Plant> getAllPlants() {
        return plants;
    }

    public Plant searchPlant(String id) {
        for (Plant p : plants) {
            if (p.getPlantId().equalsIgnoreCase(id)) {
                return p;
            }
        }
        return null;
    }

    public boolean updatePlant(String id, String name, String location,
                               int waterEveryDays, String specialInfo) {
        Plant p = searchPlant(id);
        if (p != null) {
            p.setName(name);
            p.setLocation(location);
            p.setWaterEveryDays(waterEveryDays);
            p.setSpecialInfo(specialInfo);
            return true;
        }
        return false;
    }

    public boolean deletePlant(String id) {
        Plant p = searchPlant(id);
        if (p != null) {
            plants.remove(p);
            return true;
        }
        return false;
    }

    public void sortByWatering() {
        plants.sort((a, b) -> Integer.compare(a.getWaterEveryDays(), b.getWaterEveryDays()));
    }
}