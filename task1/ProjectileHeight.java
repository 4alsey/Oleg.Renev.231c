package task1;

public class ProjectileHeight {
    public static void main(String[] args) {
        // Инициализация переменных
        double initialVelocity = 20.0; // м/с
        double time = 3.0; // секунды
        double gravity = 9.8; // м/с²
        
        // Расчет высоты: h = v0*t - (g*t²)/2
        double height = initialVelocity * time - (gravity * time * time) / 2;
        
        System.out.printf("Высота через %.1f секунд: %.2f метров%n", time, height);
    }
}