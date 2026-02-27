

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class LoginWindow extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private List<User> users;
    private BookingSystem system;

    public LoginWindow(List<User> users, BookingSystem system) {
        this.users = users;
        this.system = system;

        setTitle("Flight Booking Login");
        setSize(300, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(3, 2));
        panel.add(new JLabel("Username:"));
        usernameField = new JTextField();
        panel.add(usernameField);
        panel.add(new JLabel("Password:"));
        passwordField = new JPasswordField();
        panel.add(passwordField);

        JButton loginBtn = new JButton("Login");
        loginBtn.addActionListener(e -> handleLogin());
        panel.add(new JLabel());
        panel.add(loginBtn);

        add(panel);
        setVisible(true);
    }

    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();
        User user = AuthManager.login(username, password, users);
        if (user != null) {
            dispose();
            if (user instanceof Customer) {
                new CustomerDashboard((Customer) user, system, users);
            } else if (user instanceof Agent) {
                 new AgentDashboard((Agent) user, system, users);

            } else if (user instanceof Administrator) {
                new AdminDashboard((Administrator) user, users, system);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Invalid credentials.", "Login Failed", JOptionPane.ERROR_MESSAGE);
        }
    }
}
