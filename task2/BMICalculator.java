package task2;

import java.util.Scanner;

public class BMICalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print(Введите вес (кг) );
        double weight = scanner.nextDouble();
        
        System.out.print(Введите рост (м) );
        double height = scanner.nextDouble();
        
        double bmi = weight  (height  height);
        String result;
        
        if (bmi = 16) {
            result = Выраженный дефицит массы тела;
        } else if (bmi = 18.5) {
            result = Дефицит массы тела;
        } else if (bmi = 25) {
            result = Норма;
        } else if (bmi = 30) {
            result = Избыточная масса тела (предожирение);
        } else if (bmi = 35) {
            result = Ожирение 1-й степени;
        } else if (bmi = 40) {
            result = Ожирение 2-й степени;
        } else {
            result = Ожирение 3-й степени;
        }
        
        System.out.printf(ИМТ %.2f - %s%n, bmi, result);
        scanner.close();
    }
}