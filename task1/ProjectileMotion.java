package task1;

import java.util.Scanner;

public class ProjectileCoordinates {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Введите начальную скорость (м/с): ");
        double velocity = scanner.nextDouble();
        
        System.out.print("Введите угол броска (градусы): ");
        double angle = scanner.nextDouble();
        
        // Переводим угол в радианы
        double angleRad = Math.toRadians(angle);
        double gravity = 9.8;
        
        // Время полета: t = (2*v*sin(α))/g
        double flightTime = (2 * velocity * Math.sin(angleRad)) / gravity;
        
        System.out.printf("Время полета: %.2f секунд%n", flightTime);
        
        System.out.print("Введите момент времени для расчета координат: ");
        double time = scanner.nextDouble();
        
        if (time > flightTime) {
            System.out.println("Время превышает время полета!");
        } else {
            // Координаты: x = v*cos(α)*t, y = v*sin(α)*t - (g*t²)/2
            double x = velocity * Math.cos(angleRad) * time;
            double y = velocity * Math.sin(angleRad) * time - (gravity * time * time) / 2;
            
            System.out.printf("Координаты в момент времени %.2f с:%n", time);
            System.out.printf("x = %.2f м, y = %.2f м%n", x, y);
        }
        
        scanner.close();
    }
}