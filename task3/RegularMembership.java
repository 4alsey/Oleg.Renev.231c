public class RegularMembership extends Membership {
    private static final int OPEN_HOUR = 8;
    private static final int CLOSE_HOUR = 22;
    
    public RegularMembership(Client owner, String registrationDate, String expirationDate) {
        super(owner, registrationDate, expirationDate);
    }
    
    @Override
    public boolean hasGymAccess() { return true; }
    
    @Override
    public boolean hasPoolAccess() { return true; }
    
    @Override
    public boolean hasGroupClassesAccess() { return false; }
    
    @Override
    public boolean canEnter(int currentHour) {
        return currentHour >= OPEN_HOUR && currentHour < CLOSE_HOUR;
    }
}