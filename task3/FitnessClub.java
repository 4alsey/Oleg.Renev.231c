public class FitnessClub {
    private static final int CLUB_OPEN_HOUR = 6;
    private static final int CLUB_CLOSE_HOUR = 24;
    private static final int MAX_CAPACITY = 100;
    
    private Membership[] gymMembers;
    private Membership[] poolMembers;
    private Membership[] groupClassMembers;
    
    private int gymCount;
    private int poolCount;
    private int groupCount;
    
    public FitnessClub() {
        gymMembers = new Membership[MAX_CAPACITY];
        poolMembers = new Membership[MAX_CAPACITY];
        groupClassMembers = new Membership[MAX_CAPACITY];
        gymCount = 0;
        poolCount = 0;
        groupCount = 0;
    }
    
    public boolean registerInZone(Membership membership, ZoneType zoneType, int currentHour) {
        if (!isClubOpen(currentHour)) {
            System.out.println("Клуб закрыт. Время работы: с " + CLUB_OPEN_HOUR + " до " + CLUB_CLOSE_HOUR);
            return false;
        }
        
        if (!membership.canEnter(currentHour)) {
            System.out.println("Абонемент недействителен в это время");
            return false;
        }
        
        switch(zoneType) {
            case GYM:
                if (!membership.hasGymAccess()) {
                    System.out.println("Абонемент не дает доступ в тренажерный зал");
                    return false;
                }
                if (gymCount >= MAX_CAPACITY) {
                    System.out.println("Тренажерный зал переполнен");
                    return false;
                }
                if (!isAlreadyRegistered(membership, gymMembers, gymCount)) {
                    gymMembers[gymCount++] = membership;
                    System.out.println("Клиент " + membership.getOwner().getFirstName() + " зарегистрирован в тренажерном зале");
                    return true;
                }
                break;
                
            case POOL:
                if (!membership.hasPoolAccess()) {
                    System.out.println("Абонемент не дает доступ в бассейн");
                    return false;
                }
                if (poolCount >= MAX_CAPACITY) {
                    System.out.println("Бассейн переполнен");
                    return false;
                }
                if (!isAlreadyRegistered(membership, poolMembers, poolCount)) {
                    poolMembers[poolCount++] = membership;
                    System.out.println("Клиент " + membership.getOwner().getFirstName() + " зарегистрирован в бассейне");
                    return true;
                }
                break;
                
            case GROUP_CLASSES:
                if (!membership.hasGroupClassesAccess()) {
                    System.out.println("Абонемент не дает доступ на групповые занятия");
                    return false;
                }
                if (groupCount >= MAX_CAPACITY) {
                    System.out.println("Групповые занятия переполнены");
                    return false;
                }
                if (!isAlreadyRegistered(membership, groupClassMembers, groupCount)) {
                    groupClassMembers[groupCount++] = membership;
                    System.out.println("Клиент " + membership.getOwner().getFirstName() + " зарегистрирован на групповые занятия");
                    return true;
                }
                break;
        }
        
        System.out.println("Клиент уже зарегистрирован в этой зоне");
        return false;
    }
    
    private boolean isAlreadyRegistered(Membership membership, Membership[] array, int count) {
        for (int i = 0; i < count; i++) {
            if (array[i].getOwner().getId() == membership.getOwner().getId()) {
                return true;
            }
        }
        return false;
    }
    
    private boolean isClubOpen(int currentHour) {
        return currentHour >= CLUB_OPEN_HOUR && currentHour < CLUB_CLOSE_HOUR;
    }
    
    public void closeClub() {
        System.out.println("Клуб закрывается. Все клиенты покидают зал.");
        
        for (int i = 0; i < gymCount; i++) {
            System.out.println("Клиент " + gymMembers[i].getOwner().getFirstName() + " покинул тренажерный зал");
        }
        
        for (int i = 0; i < poolCount; i++) {
            System.out.println("Клиент " + poolMembers[i].getOwner().getFirstName() + " покинул бассейн");
        }
        
        for (int i = 0; i < groupCount; i++) {
            System.out.println("Клиент " + groupClassMembers[i].getOwner().getFirstName() + " покинул групповые занятия");
        }
        
        gymCount = 0;
        poolCount = 0;
        groupCount = 0;
    }
    
    public Membership changeMembership(Client client, Membership newMembership) {
        removeClientFromAllZones(client);
        System.out.println("Абонемент изменен для клиента " + client.getFirstName());
        return newMembership;
    }
    
    private void removeClientFromAllZones(Client client) {
        removeFromZone(client, gymMembers, gymCount);
        removeFromZone(client, poolMembers, poolCount);
        removeFromZone(client, groupClassMembers, groupCount);
    }
    
    private void removeFromZone(Client client, Membership[] array, int count) {
        for (int i = 0; i < count; i++) {
            if (array[i].getOwner().getId() == client.getId()) {
                for (int j = i; j < count - 1; j++) {
                    array[j] = array[j + 1];
                }
                break;
            }
        }
    }
    
    public void printCurrentVisitors() {
        System.out.println("\n=== Текущие посетители ===");
        System.out.println("Тренажерный зал (" + gymCount + " чел.):");
        for (int i = 0; i < gymCount; i++) {
            System.out.println("  " + gymMembers[i].getOwner());
        }
        
        System.out.println("Бассейн (" + poolCount + " чел.):");
        for (int i = 0; i < poolCount; i++) {
            System.out.println("  " + poolMembers[i].getOwner());
        }
        
        System.out.println("Групповые занятия (" + groupCount + " чел.):");
        for (int i = 0; i < groupCount; i++) {
            System.out.println("  " + groupClassMembers[i].getOwner());
        }
    }
}