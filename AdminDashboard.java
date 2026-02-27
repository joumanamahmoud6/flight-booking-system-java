
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import java.util.UUID;

public class AdminDashboard extends JFrame {
    public AdminDashboard(Administrator admin, List<User> users, BookingSystem system) {
        setTitle("Admin Dashboard - " + admin.getName());
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(3, 1));

        JButton createUserBtn = new JButton("Create New User");
        JButton manageAccessBtn = new JButton("Manage Access (N/A)");
        JButton logoutBtn = new JButton("Logout");

       
         createUserBtn.addActionListener(e -> {
    String[] roles = {"Customer", "Agent", "Admin"};
    String role = (String) JOptionPane.showInputDialog(this, "Select role:", "User Role",
            JOptionPane.QUESTION_MESSAGE, null, roles, roles[0]);

    if (role == null) return;

    String username = JOptionPane.showInputDialog(this, "Username:");
    String password = JOptionPane.showInputDialog(this, "Password (min 6 chars):");

    if (password.length() < 6 || !password.matches(".*\\d.*") || !password.matches(".*[a-zA-Z].*")) {
        JOptionPane.showMessageDialog(this, "Password must be at least 6 characters with letters and numbers.");
        return;
    }

    String name = JOptionPane.showInputDialog(this, "Full Name:");
    String email = JOptionPane.showInputDialog(this, "Email:");
    String phone = JOptionPane.showInputDialog(this, "Phone Number:");

    User newUser = null;

    if (role.equals("Customer")) {
        String address = JOptionPane.showInputDialog(this, "Address:");
        newUser = new Customer("U" + UUID.randomUUID(), username, password, name, email, phone,
                "C" + UUID.randomUUID(), address);
    } else if (role.equals("Agent")) {
        newUser = new Agent("U" + UUID.randomUUID(), username, password, name, email, phone,
                "A" + UUID.randomUUID()); 
    } else if (role.equals("Admin")) {
        newUser = new Administrator("U" + UUID.randomUUID(), username, password, name, email, phone,
                "AD" + UUID.randomUUID()); 
    }

    if (newUser != null) {
        users.add(newUser);
        FileManager.saveUsers("data/users.txt", users);
        JOptionPane.showMessageDialog(this, role + " created and saved.");
    }
});


        logoutBtn.addActionListener(e -> {
            dispose();
            new LoginWindow(users, system);
        });

        panel.add(createUserBtn);
        panel.add(manageAccessBtn);
        panel.add(logoutBtn);

        add(panel);
        setVisible(true);
    }
}

