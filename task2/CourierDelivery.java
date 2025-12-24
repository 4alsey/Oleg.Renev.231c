package task2;

public class CourierDelivery {
    public static void main(String[] args) {
        int floors = 10;
        int apartmentsPerFloor = 5;
        
        for (int floor = 1; floor <= floors; floor++) {
            for (int apartment = 1; apartment <= apartmentsPerFloor; apartment++) {
                System.out.println("Этаж " + floor + ", квартира " + apartment + 
                                 " - посылка доставлена");
            }
        }
    }
}