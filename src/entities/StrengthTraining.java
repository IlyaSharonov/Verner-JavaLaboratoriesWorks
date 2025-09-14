package entities;

public class StrengthTraining extends Training {
    private int sets;
    private int reps;
    private double weight;

    public StrengthTraining(String name, int duration, double intensity,
                            String carModel, int sets, int reps, double weight) {
        super(name, duration, intensity, carModel);
        this.sets = sets;
        this.reps = reps;
        this.weight = weight;
    }

    public int getSets() { return sets; }
    public void setSets(int sets) { this.sets = sets; }

    public int getReps() { return reps; }
    public void setReps(int reps) { this.reps = reps; }

    public double getWeight() { return weight; }
    public void setWeight(double weight) { this.weight = weight; }

    @Override
    public double calculateCalories() {
        return sets * reps * weight * 0.1 * intensity * (carModel.length() * 0.05 + 1);
    }

    @Override
    public double calculateCarbonFootprint() {
        return weight * 0.01;
    }

    @Override
    public String toJSON() {
        return String.format("{\"type\":\"strength\",\"name\":\"%s\",\"duration\":%d,\"intensity\":%.1f," +
                        "\"carModel\":\"%s\",\"sets\":%d,\"reps\":%d,\"weight\":%.1f}",
                name, duration, intensity, carModel, sets, reps, weight);
    }

    @Override
    public void saveToFile(String filename) {
        // Простая реализация сохранения
        try (java.io.PrintWriter writer = new java.io.PrintWriter(new java.io.FileWriter(filename, true))) {
            writer.println("Strength Training: " + name + " | Car: " + carModel + " | Sets: " + sets);
        } catch (java.io.IOException e) {
            System.out.println("Ошибка при сохранении тренировки: " + e.getMessage());
        }
    }

    @Override
    public void loadFromFile(String filename) {
        // Базовая реализация загрузки (можно расширить)
        System.out.println("Загрузка данных силовой тренировки из: " + filename);
    }

    @Override
    public void fromJSON(String json) {
        // Простая реализация парсинга JSON
        System.out.println("Парсинг JSON для силовой тренировки");
    }
}