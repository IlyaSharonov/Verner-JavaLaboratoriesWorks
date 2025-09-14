package services;

import entities.Training;
import entities.Meal;
import entities.CardioTraining;    // ← Добавьте этот импорт
import entities.StrengthTraining;
import interfaces.FileOperations;

import java.util.ArrayList;
import java.util.List;

public class FitnessService implements FileOperations {
    private List<Training> trainings;
    private List<Meal> meals;
    private String userCar;

    public FitnessService(String userCar) {
        this.trainings = new ArrayList<>();
        this.meals = new ArrayList<>();
        this.userCar = userCar;
    }

    // Добавьте эти геттеры:
    public String getUserCar() { return userCar; }
    public List<Training> getTrainings() { return new ArrayList<>(trainings); } // возвращаем копию
    public List<Meal> getMeals() { return new ArrayList<>(meals); } // возвращаем копию

    public void addTraining(Training training) {
        trainings.add(training);
        System.out.println("Тренировка добавлена: " + training.getName());
    }

    public void addMeal(Meal meal) {
        meals.add(meal);
        System.out.println("Прием пищи добавлен: " + meal.getName());
    }

    public double getTotalCaloriesBurned() {
        return trainings.stream().mapToDouble(Training::calculateCalories).sum();
    }

    public double getTotalCaloriesConsumed() {
        return meals.stream().mapToDouble(Meal::calculateCalories).sum();
    }

    public double getTotalCarbonFootprint() {
        double trainingFootprint = trainings.stream().mapToDouble(Training::calculateCarbonFootprint).sum();
        double mealFootprint = meals.stream().mapToDouble(Meal::calculateCarbonFootprint).sum();
        return trainingFootprint + mealFootprint - (userCar.equalsIgnoreCase("Электромобиль") ? 2.0 : 0);
    }

    public void showAllTrainings() {
        System.out.println("\n=== Все тренировки ===");
        if (trainings.isEmpty()) {
            System.out.println("Тренировок пока нет");
            return;
        }
        for (int i = 0; i < trainings.size(); i++) {
            Training training = trainings.get(i);
            System.out.printf("%d. %s: %.1f калорий, %.1f кг CO2 (Авто: %s)%n",
                    i + 1, training.getName(), training.calculateCalories(),
                    training.calculateCarbonFootprint(), training.getCarModel());
        }
    }

    public void showAllMeals() {
        System.out.println("\n=== Все приемы пищи ===");
        if (meals.isEmpty()) {
            System.out.println("Приемов пищи пока нет");
            return;
        }
        for (int i = 0; i < meals.size(); i++) {
            Meal meal = meals.get(i);
            System.out.printf("%d. %s: %.1f калорий, %.3f кг CO2 (%s)%n",
                    i + 1, meal.getName(), meal.calculateCalories(),
                    meal.calculateCarbonFootprint(), meal.isEcoFriendly() ? "Эко" : "Обычное");
        }
    }

    private static void showStatistics(FitnessService service) {
        System.out.println("\n=== Статистика AutoFit ===");
        System.out.printf("Сожжено калорий: %.1f%n", service.getTotalCaloriesBurned());
        System.out.printf("Потреблено калорий: %.1f%n", service.getTotalCaloriesConsumed());
        System.out.printf("Углеродный след: %.3f кг CO2%n", service.getTotalCarbonFootprint());

        double balance = service.getTotalCaloriesBurned() - service.getTotalCaloriesConsumed();
        if (balance > 0) {
            System.out.printf("Баланс калорий: +%.1f (дефицит)%n", balance);
        } else {
            System.out.printf("Баланс калорий: %.1f (профицит)%n", balance);
        }

        // Показываем детали только если есть данные
        if (!service.getTrainings().isEmpty()) {
            service.showAllTrainings();
        }
        if (!service.getMeals().isEmpty()) {
            service.showAllMeals();
        }

        // Добавим экологическую оценку
        double carbonFootprint = service.getTotalCarbonFootprint();
        if (carbonFootprint < 5) {
            System.out.println("🌿 Экологическая оценка: Отлично! Малый углеродный след");
        } else if (carbonFootprint < 10) {
            System.out.println("✅ Экологическая оценка: Хорошо");
        } else {
            System.out.println("⚠️  Экологическая оценка: Можно улучшить");
        }
    }

    @Override
    public void saveToFile(String filename) {
        try (java.io.PrintWriter writer = new java.io.PrintWriter(new java.io.FileWriter(filename))) {
            writer.println("=== AutoFit Data Export ===");
            writer.println("Дата: " + java.time.LocalDateTime.now());
            writer.println("Автомобиль пользователя: " + userCar);
            writer.println("==================================");

            writer.println("\n--- Общая статистика ---");
            writer.printf("Сожжено калорий: %.1f%n", getTotalCaloriesBurned());
            writer.printf("Потреблено калорий: %.1f%n", getTotalCaloriesConsumed());
            writer.printf("Углеродный след: %.3f кг CO2%n", getTotalCarbonFootprint());

            double balance = getTotalCaloriesBurned() - getTotalCaloriesConsumed();
            if (balance > 0) {
                writer.printf("Баланс калорий: +%.1f (дефицит)%n", balance);
            } else {
                writer.printf("Баланс калорий: %.1f (профицит)%n", balance);
            }

            writer.println("\n--- Тренировки ---");
            if (trainings.isEmpty()) {
                writer.println("Тренировок нет");
            } else {
                for (int i = 0; i < trainings.size(); i++) {
                    Training training = trainings.get(i);
                    writer.printf("%d. %s%n", i + 1, training.getName());
                    writer.printf("   Автомобиль: %s%n", training.getCarModel());
                    writer.printf("   Длительность: %d мин%n", training.getDuration());
                    writer.printf("   Интенсивность: %.1f%n", training.getIntensity());
                    writer.printf("   Сожжено калорий: %.1f%n", training.calculateCalories());
                    writer.printf("   Углеродный след: %.3f кг CO2%n", training.calculateCarbonFootprint());

                    if (training instanceof CardioTraining) {
                        CardioTraining cardio = (CardioTraining) training;
                        writer.printf("   Дистанция: %.2f км%n", cardio.getDistance());
                        writer.printf("   Тип: %s%n", cardio.getCardioType());
                    } else if (training instanceof StrengthTraining) {
                        StrengthTraining strength = (StrengthTraining) training;
                        writer.printf("   Подходы: %d%n", strength.getSets());
                        writer.printf("   Повторения: %d%n", strength.getReps());
                        writer.printf("   Вес: %.1f кг%n", strength.getWeight());
                    }
                    writer.println();
                }
            }

            writer.println("--- Приемы пищи ---");
            if (meals.isEmpty()) {
                writer.println("Приемов пищи нет");
            } else {
                for (int i = 0; i < meals.size(); i++) {
                    Meal meal = meals.get(i);
                    writer.printf("%d. %s%n", i + 1, meal.getName());
                    writer.printf("   Калории: %.1f%n", meal.getCalories());
                    writer.printf("   Белки: %.1f г%n", meal.getProtein());
                    writer.printf("   Углеводы: %.1f г%n", meal.getCarbs());
                    writer.printf("   Жиры: %.1f г%n", meal.getFat());
                    writer.printf("   Тип: %s%n", meal.getFoodType());
                    writer.printf("   Экологически чистое: %s%n", meal.isEcoFriendly() ? "Да" : "Нет");
                    writer.printf("   Углеродный след: %.3f кг CO2%n", meal.calculateCarbonFootprint());
                    writer.println();
                }
            }

            writer.println("=== Конец отчета ===");
            System.out.println("Данные сохранены в файл: " + filename);

        } catch (java.io.IOException e) {
            System.out.println("Ошибка при сохранении: " + e.getMessage());
        }
    }

    @Override
    public void loadFromFile(String filename) {
        System.out.println("Загрузка из файла: " + filename);
        // Реализация загрузки может быть добавлена позже
    }
}