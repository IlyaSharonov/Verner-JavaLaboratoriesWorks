package utils;

import services.FitnessService;
import java.io.FileWriter;
import java.io.IOException;

public class JSONManager {

    public void exportToJSON(FitnessService service, String filename) {
        try (FileWriter writer = new FileWriter(filename)) {
            // Ручная реализация JSON без внешних библиотек
            writer.write("{\n");
            writer.write("  \"autoFitData\": {\n");
            writer.write("    \"userCar\": \"" + escapeJson(service.getUserCar()) + "\",\n");
            writer.write("    \"trainingsCount\": " + service.getTrainings().size() + ",\n");
            writer.write("    \"mealsCount\": " + service.getMeals().size() + ",\n");
            writer.write("    \"totalCaloriesBurned\": " + service.getTotalCaloriesBurned() + ",\n");
            writer.write("    \"totalCarbonFootprint\": " + service.getTotalCarbonFootprint() + "\n");
            writer.write("  }\n");
            writer.write("}");

            System.out.println("Данные экспортированы в JSON: " + filename);
        } catch (IOException e) {
            System.out.println("Ошибка при экспорте JSON: " + e.getMessage());
        }
    }

    private String escapeJson(String input) {
        if (input == null) return "";
        return input.replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\t", "\\t");
    }
}