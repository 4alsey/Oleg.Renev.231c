package task2;

public class TrafficLight {
    public static void main(String[] args) {
        int colorCode = (int) (Math.random() * 3);
        String color;
        
        switch (colorCode) {
            case 0:
                color = "Красный";
                break;
            case 1:
                color = "Зеленый";
                break;
            case 2:
                color = "Желтый";
                break;
            default:
                color = "Неизвестный";
        }
        
        System.out.println("Цвет светофора: " + color);
    }
}