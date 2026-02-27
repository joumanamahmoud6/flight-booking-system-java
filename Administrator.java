
public class Administrator extends User {
    private String adminId;

    public Administrator(String userId, String username, String password, String name,
                         String email, String contactInfo, String adminId) {
        super(userId, username, password, name, email, contactInfo);
        this.adminId = adminId;
    }

    public String getAdminId() {
        return adminId;
    }

    public void showMenu() {
        System.out.println("=== Administrator Menu ===");
        System.out.println("1. Create User");
        System.out.println("2. Manage System Settings");
        System.out.println("3. View System Logs");
        System.out.println("4. Manage User Access");
        System.out.println("5. Logout");
    }
}
