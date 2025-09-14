import entities.CardioTraining;
import entities.StrengthTraining;
import entities.Meal;
import services.FitnessService;
import utils.FileManager;
import utils.JSONManager;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("🚗💪 Добро пожаловать в AutoFit! 💪🚗");
        System.out.println("Фитнес-помощник для автолюбителей");
        System.out.print("Введите марку вашего автомобиля: ");
        String userCar = scanner.nextLine();

        FitnessService fitnessService = new FitnessService(userCar);
        FileManager fileManager = new FileManager();
        JSONManager jsonManager = new JSONManager();

        boolean running = true;
        while (running) {
            printMenu();
            int choice = getIntInput(scanner, "Выберите опцию: ");

            switch (choice) {
                case 1 -> addTraining(scanner, fitnessService);
                case 2 -> addMeal(scanner, fitnessService);
                case 3 -> showStatistics(fitnessService);
                case 4 -> fileManager.saveToFile(fitnessService, "fitness_data.txt");
                case 5 -> jsonManager.exportToJSON(fitnessService, "fitness_data.json");
                case 6 -> {
                    System.out.println("До свидания! 🚗");
                    running = false;
                }
                default -> System.out.println("Неверный выбор!");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n=== AutoFit Menu ===");
        System.out.println("1. Добавить тренировку");
        System.out.println("2. Добавить прием пищи");
        System.out.println("3. Показать статистику");
        System.out.println("4. Сохранить в файл");
        System.out.println("5. Экспорт в JSON");
        System.out.println("6. Выход");
    }

    private static int getIntInput(Scanner scanner, String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.println("Пожалуйста, введите число!");
            scanner.next();
            System.out.print(prompt);
        }
        int value = scanner.nextInt();
        scanner.nextLine(); // consume newline
        return value;
    }

    private static void addTraining(Scanner scanner, FitnessService service) {
        System.out.println("\nВыберите тип тренировки:");
        System.out.println("1. Кардио (бег, велосипед)");
        System.out.println("2. Силовая (тренажеры, weights)");
        int type = getIntInput(scanner, "Ваш выбор: ");

        System.out.print("Название тренировки: ");
        String name = scanner.nextLine();
        int duration = getIntInput(scanner, "Длительность (мин): ");
        double intensity = getIntInput(scanner, "Интенсивность (1-10): ");
        System.out.print("Модель автомобиля для поездки: ");
        String carModel = scanner.nextLine();

        if (type == 1) {
            double distance = getIntInput(scanner, "Дистанция (км): ");
            System.out.print("Тип кардио: ");
            String cardioType = scanner.nextLine();
            service.addTraining(new CardioTraining(name, duration, intensity, carModel, distance, cardioType));
        } else {
            int sets = getIntInput(scanner, "Подходы: ");
            int reps = getIntInput(scanner, "Повторения: ");
            double weight = getIntInput(scanner, "Вес (кг): ");
            service.addTraining(new StrengthTraining(name, duration, intensity, carModel, sets, reps, weight));
        }
    }

    private static void addMeal(Scanner scanner, FitnessService service) {
        System.out.print("Название блюда: ");
        String name = scanner.nextLine();
        double calories = getIntInput(scanner, "Калории: ");
        double protein = getIntInput(scanner, "Белки (г): ");
        double carbs = getIntInput(scanner, "Углеводы (г): ");
        double fat = getIntInput(scanner, "Жиры (г): ");
        System.out.print("Тип пищи: ");
        String foodType = scanner.nextLine();
        System.out.print("Экологически чистое? (true/false): ");
        boolean ecoFriendly = scanner.nextBoolean();
        scanner.nextLine(); // consume newline

        service.addMeal(new Meal(name, calories, protein, carbs, fat, foodType, ecoFriendly));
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

        service.showAllTrainings();
        service.showAllMeals();
    }
}