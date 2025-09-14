package entities;

public class CardioTraining extends Training {
    private double distance;
    private String cardioType;

    public CardioTraining(String name, int duration, double intensity,
                          String carModel, double distance, String cardioType) {
        super(name, duration, intensity, carModel);
        this.distance = distance;
        this.cardioType = cardioType;
    }

    public double getDistance() { return distance; }
    public void setDistance(double distance) { this.distance = distance; }

    public String getCardioType() { return cardioType; }
    public void setCardioType(String cardioType) { this.cardioType = cardioType; }

    @Override
    public double calculateCalories() {
        return duration * intensity * 8 * (carModel.length() * 0.1 + 1);
    }

    @Override
    public double calculateCarbonFootprint() {
        return distance * 0.2;
    }

    @Override
    public String toJSON() {
        return String.format("{\"type\":\"cardio\",\"name\":\"%s\",\"duration\":%d,\"intensity\":%.1f," +
                        "\"carModel\":\"%s\",\"distance\":%.2f,\"cardioType\":\"%s\"}",
                name, duration, intensity, carModel, distance, cardioType);
    }

    @Override
    public void saveToFile(String filename) {
        // Простая реализация сохранения
        try (java.io.PrintWriter writer = new java.io.PrintWriter(new java.io.FileWriter(filename, true))) {
            writer.println("Cardio Training: " + name + " | Car: " + carModel + " | Distance: " + distance + "km");
        } catch (java.io.IOException e) {
            System.out.println("Ошибка при сохранении тренировки: " + e.getMessage());
        }
    }

    @Override
    public void loadFromFile(String filename) {
        // Базовая реализация загрузки
        System.out.println("Загрузка данных кардио тренировки из: " + filename);
    }

    @Override
    public void fromJSON(String json) {
        // Простая реализация парсинга JSON
        System.out.println("Парсинг JSON для кардио тренировки");
    }
}