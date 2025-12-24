package task1;

import java.util.Scanner;

public class SeasonFinder {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Введите номер месяца (1-12): ");
        int month = scanner.nextInt();
        
        if (month >= 1 && month <= 12) {
            String season;
            if (month == 12 || month == 1 || month == 2) {
                season = "зима";
            } else if (month >= 3 && month <= 5) {
                season = "весна";
            } else if (month >= 6 && month <= 8) {
                season = "лето";
            } else {
                season = "осень";
            }
            System.out.println("Время года: " + season);
        } else {
            System.out.println("Некорректный номер месяца!");
        }
        
        scanner.close();
    }
}