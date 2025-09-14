package entities;

import interfaces.CalorieCalculable;
import interfaces.FileOperations;
import interfaces.JSONOperations;

public class Meal implements CalorieCalculable, FileOperations, JSONOperations {
    private String name;
    private double calories;
    private double protein;
    private double carbs;
    private double fat;
    private String foodType;
    private boolean ecoFriendly;

    public Meal(String name, double calories, double protein,
                double carbs, double fat, String foodType, boolean ecoFriendly) {
        this.name = name;
        this.calories = calories;
        this.protein = protein;
        this.carbs = carbs;
        this.fat = fat;
        this.foodType = foodType;
        this.ecoFriendly = ecoFriendly;
    }

    // Геттеры и сеттеры
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getCalories() { return calories; }
    public void setCalories(double calories) { this.calories = calories; }

    public double getProtein() { return protein; }
    public void setProtein(double protein) { this.protein = protein; }

    public double getCarbs() { return carbs; }
    public void setCarbs(double carbs) { this.carbs = carbs; }

    public double getFat() { return fat; }
    public void setFat(double fat) { this.fat = fat; }

    public String getFoodType() { return foodType; }
    public void setFoodType(String foodType) { this.foodType = foodType; }

    public boolean isEcoFriendly() { return ecoFriendly; }
    public void setEcoFriendly(boolean ecoFriendly) { this.ecoFriendly = ecoFriendly; }

    @Override
    public double calculateCalories() {
        return calories;
    }

    @Override
    public double calculateCarbonFootprint() {
        double baseFootprint = calories * 0.001;
        return ecoFriendly ? baseFootprint * 0.5 : baseFootprint;
    }

    @Override
    public void saveToFile(String filename) {
        // Реализация сохранения
        try (java.io.PrintWriter writer = new java.io.PrintWriter(new java.io.FileWriter(filename, true))) {
            writer.println("Meal: " + name + " | Calories: " + calories + " | Eco: " + ecoFriendly);
        } catch (java.io.IOException e) {
            System.out.println("Ошибка при сохранении приема пищи: " + e.getMessage());
        }
    }

    @Override
    public void loadFromFile(String filename) {
        // Реализация загрузки
        System.out.println("Загрузка данных приема пищи из: " + filename);
    }

    @Override
    public String toJSON() {
        return String.format("{\"name\":\"%s\",\"calories\":%.1f,\"protein\":%.1f," +
                        "\"carbs\":%.1f,\"fat\":%.1f,\"foodType\":\"%s\",\"ecoFriendly\":%b}",
                name, calories, protein, carbs, fat, foodType, ecoFriendly);
    }

    @Override
    public void fromJSON(String json) {
        // Реализация парсинга
        System.out.println("Парсинг JSON для приема пищи");
    }
}