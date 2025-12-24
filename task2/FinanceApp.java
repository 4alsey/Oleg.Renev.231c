package task2;

import java.util.HashMap;
import java.util.Scanner;

public class FinanceTracker {
    private static HashMap<String, Double> dailyExpenses = new HashMap<>();
    private static final String[] DAYS = {"Понедельник", "Вторник", "Среда", "Четверг", 
                                        "Пятница", "Суббота", "Воскресенье"};
    private static final double USD_RATE = 0.095; // Курс SEK to USD
    private static final double EUR_RATE = 0.087; // Курс SEK to EUR
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            printMenu();
            int choice = scanner.nextInt();
            
            switch (choice) {
                case 1:
                    addExpense(scanner);
                    break;
                case 2:
                    showTotal();
                    break;
                case 3:
                    convertCurrency(scanner);
                    break;
                case 4:
                    showDailyExpenses();
                    break;
                case 5:
                    System.out.println("Выход из приложения...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Неверный выбор!");
            }
        }
    }
    
    private static void printMenu() {
        System.out.println("\n=== Финансовое приложение ===");
        System.out.println("1. Внести расходы за день");
        System.out.println("2. Показать общую сумму расходов");
        System.out.println("3. Конвертировать в другую валюту");
        System.out.println("4. Показать расходы по дням");
        System.out.println("5. Выход");
        System.out.print("Выберите действие: ");
    }
    
    private static void addExpense(Scanner scanner) {
        System.out.println("\nВыберите день недели:");
        for (int i = 0; i < DAYS.length; i++) {
            System.out.println((i + 1) + ". " + DAYS[i]);
        }
        
        int dayChoice = scanner.nextInt();
        if (dayChoice < 1 || dayChoice > DAYS.length) {
            System.out.println("Неверный выбор дня!");
            return;
        }
        
        System.out.print("Введите сумму расходов за " + DAYS[dayChoice - 1] + " (SEK): ");
        double amount = scanner.nextDouble();
        
        String day = DAYS[dayChoice - 1];
        dailyExpenses.put(day, dailyExpenses.getOrDefault(day, 0.0) + amount);
        
        System.out.println("Расходы за " + day + " добавлены: " + amount + " SEK");
    }
    
    private static void showTotal() {
        double total = dailyExpenses.values().stream().mapToDouble(Double::doubleValue).sum();
        System.out.printf("\nОбщая сумма расходов за неделю: %.2f SEK%n", total);
    }
    
    private static void convertCurrency(Scanner scanner) {
        double total = dailyExpenses.values().stream().mapToDouble(Double::doubleValue).sum();
        
        System.out.println("\nВыберите валюту для конвертации:");
        System.out.println("1. Доллары (USD)");
        System.out.println("2. Евро (EUR)");
        int choice = scanner.nextInt();
        
        switch (choice) {
            case 1:
                double usd = total * USD_RATE;
                System.out.printf("Общая сумма в долларах: %.2f USD%n", usd);
                break;
            case 2:
                double eur = total * EUR_RATE;
                System.out.printf("Общая сумма в евро: %.2f EUR%n", eur);
                break;
            default:
                System.out.println("Неверный выбор!");
        }
    }
    
    private static void showDailyExpenses() {
        System.out.println("\nРасходы по дням:");
        for (String day : DAYS) {
            double amount = dailyExpenses.getOrDefault(day, 0.0);
            System.out.printf("%s: %.2f SEK%n", day, amount);
        }
    }
}