public class Main {
    public static void main(String[] args) {
        FitnessClub club = new FitnessClub();
        
        // Создаем клиентов
        Client client1 = new Client("Иван", "Иванов", 1990);
        Client client2 = new Client("Мария", "Петрова", 1985);
        Client client3 = new Client("Алексей", "Сидоров", 1995);
        
        // Создаем абонементы
        Membership regular1 = new RegularMembership(client1, "2024-01-15", "2024-07-15");
        Membership vip1 = new VIPMembership(client2, "2024-01-10", "2024-12-31");
        Membership regular2 = new RegularMembership(client3, "2024-01-20", "2024-06-20");
        
        // Регистрируем в зонах (время 10:00 - клуб открыт)
        System.out.println("=== Регистрация в зонах (10:00) ===");
        club.registerInZone(regular1, ZoneType.GYM, 10);
        club.registerInZone(regular1, ZoneType.POOL, 10);
        club.registerInZone(regular1, ZoneType.GROUP_CLASSES, 10); // Обычный не имеет доступа
        
        club.registerInZone(vip1, ZoneType.GYM, 10);
        club.registerInZone(vip1, ZoneType.POOL, 10);
        club.registerInZone(vip1, ZoneType.GROUP_CLASSES, 10); // VIP имеет доступ
        
        club.registerInZone(regular2, ZoneType.GYM, 10);
        
        // Пытаемся зайти ночью (время 5:00 - клуб закрыт)
        System.out.println("\n=== Попытка входа ночью (5:00) ===");
        club.registerInZone(regular2, ZoneType.POOL, 5);
        
        // Показываем текущих посетителей
        club.printCurrentVisitors();
        
        // Меняем абонемент
        System.out.println("\n=== Смена абонемента ===");
        Membership newVip = new VIPMembership(client1, "2024-01-20", "2024-12-31");
        club.changeMembership(client1, newVip);
        
        // Теперь обычный клиент стал VIP и может зайти на групповые занятия
        System.out.println("\n=== Новый доступ после смены абонемента (15:00) ===");
        club.registerInZone(newVip, ZoneType.GROUP_CLASSES, 15);
        
        // Закрываем клуб
        System.out.println("\n=== Закрытие клуба ===");
        club.closeClub();
        
        club.printCurrentVisitors();
    }
}