package entities;

import interfaces.CalorieCalculable;
import interfaces.FileOperations;
import interfaces.JSONOperations;

public abstract class Training implements CalorieCalculable, FileOperations, JSONOperations {
    protected String name;
    protected int duration;
    protected double intensity;
    protected String carModel;

    public Training(String name, int duration, double intensity, String carModel) {
        this.name = name;
        this.duration = duration;
        this.intensity = intensity;
        this.carModel = carModel;
    }

    // Добавьте эти геттеры:
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }

    public double getIntensity() { return intensity; }
    public void setIntensity(double intensity) { this.intensity = intensity; }

    public String getCarModel() { return carModel; }
    public void setCarModel(String carModel) { this.carModel = carModel; }

    @Override
    public void saveToFile(String filename) {
        // Реализация в потомках
    }

    @Override
    public void loadFromFile(String filename) {
        // Реализация в потомках
    }

    @Override
    public String toJSON() {
        // Базовая реализация JSON
        return String.format("{\"name\":\"%s\",\"duration\":%d,\"intensity\":%.1f,\"carModel\":\"%s\"}",
                name, duration, intensity, carModel);
    }

    @Override
    public void fromJSON(String json) {
        // Реализация парсинга JSON
    }
}