package task2;

import java.util.Scanner;

public class GuessNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int secretNumber = (int) (Math.random() * 100) + 1;
        int attempts = 3;
        
        System.out.println("Угадайте число от 1 до 100. У вас " + attempts + " попытки.");
        
        for (int i = 1; i <= attempts; i++) {
            System.out.print("Попытка " + i + ": ");
            int guess = scanner.nextInt();
            
            if (guess == secretNumber) {
                System.out.println("Поздравляем! Вы угадали число!");
                break;
            } else if (guess < secretNumber) {
                System.out.println("Загаданное число больше");
            } else {
                System.out.println("Загаданное число меньше");
            }
            
            if (i == attempts) {
                System.out.println("Попытки закончились. Загаданное число: " + secretNumber);
            }
        }
        
        scanner.close();
    }
}