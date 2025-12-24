public class Client {
    private static int nextId = 1;
    
    private final int id;
    private final String firstName;
    private final String lastName;
    private final int birthYear;
    
    public Client(String firstName, String lastName, int birthYear) {
        this.id = nextId++;
        this.firstName = firstName;
        this.lastName = lastName;
        this.birthYear = birthYear;
    }
    
    public int getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public int getBirthYear() { return birthYear; }
    
    @Override
    public String toString() {
        return "Client{id=" + id + ", name='" + firstName + " " + lastName + "', birthYear=" + birthYear + "}";
    }
}