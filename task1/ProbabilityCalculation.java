package task1;

import java.util.Scanner;

public class ProbabilityCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Введите количество торпед (n): ");
        int n = scanner.nextInt();
        
        System.out.print("Введите вероятность попадания торпеды (p): ");
        double p = scanner.nextDouble();
        
        System.out.print("Введите вероятность затопления лодки (p1): ");
        double p1 = scanner.nextDouble();
        
        double q = (1 - p) * (1 - p1);
        double probability;
        
        if (q == 1) {
            probability = 0;
        } else {
            probability = p * p1 * (1 - Math.pow(q, n)) / (1 - q);
        }
        
        System.out.printf("Вероятность P(A) = %.6f%n", probability);
        System.out.printf("В процентах: %.2f%%%n", probability * 100);
        
        scanner.close();
    }
}