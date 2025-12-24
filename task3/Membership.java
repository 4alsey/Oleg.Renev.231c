public abstract class Membership {
    protected final Client owner;
    protected final String registrationDate;
    protected final String expirationDate;
    
    public Membership(Client owner, String registrationDate, String expirationDate) {
        this.owner = owner;
        this.registrationDate = registrationDate;
        this.expirationDate = expirationDate;
    }
    
    public Client getOwner() { return owner; }
    public String getRegistrationDate() { return registrationDate; }
    public String getExpirationDate() { return expirationDate; }
    
    public abstract boolean hasGymAccess();
    public abstract boolean hasPoolAccess();
    public abstract boolean hasGroupClassesAccess();
    public abstract boolean canEnter(int currentHour);
    
    @Override
    public String toString() {
        return getClass().getSimpleName() + "{owner=" + owner + ", regDate=" + registrationDate + 
               ", expDate=" + expirationDate + "}";
    }
}