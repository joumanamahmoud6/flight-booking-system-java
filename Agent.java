
public class Agent extends User {
    private String agentId;

    public Agent(String userId, String username, String password, String name,
                 String email, String contactInfo, String agentId) {
        super(userId, username, password, name, email, contactInfo);
        this.agentId = agentId;
    }

    public String getAgentId() {
        return agentId;
    }

    public void showMenu() {
        System.out.println("=== Agent Menu ===");
        System.out.println("1. Add New Flight");
        System.out.println("2. Modify Flight");
        System.out.println("3. Create Booking for Customer");
        System.out.println("4. View Reports");
        System.out.println("5. Logout");
    }
}
