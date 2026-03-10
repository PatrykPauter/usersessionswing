import javax.swing.*;
import java.awt.*;
import java.util.HashMap;

public class Main {

    private static HashMap<String, String> users = new HashMap<>();
    private static HashMap<String, String> roles = new HashMap<>();

    static {
        users.put("admin", "admin123");
        users.put("user", "user123");

        roles.put("admin", "Admin");
        roles.put("user", "User");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().showLoginWindow());
    }

    private void showLoginWindow() {
        JFrame loginFrame = new JFrame("Logowanie");
        loginFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        loginFrame.setSize(300, 180);
        loginFrame.setLayout(new BorderLayout());
        loginFrame.setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(3, 2, 5, 5));
        JLabel userLabel = new JLabel("Login:");
        JTextField userField = new JTextField();
        JLabel passLabel = new JLabel("Hasło:");
        JPasswordField passField = new JPasswordField();

        panel.add(userLabel);
        panel.add(userField);
        panel.add(passLabel);
        panel.add(passField);

        JButton loginButton = new JButton("Zaloguj");
        JLabel messageLabel = new JLabel("", SwingConstants.CENTER);

        loginButton.addActionListener(e -> {
            String login = userField.getText();
            String password = new String(passField.getPassword());

            if (users.containsKey(login) && users.get(login).equals(password)) {
                String role = roles.get(login);
                loginFrame.dispose();
                showMainWindow(login, role);
            } else {
                messageLabel.setText("Niepoprawny login lub hasło");
                messageLabel.setForeground(Color.RED);
            }
        });

        loginFrame.add(panel, BorderLayout.CENTER);
        loginFrame.add(loginButton, BorderLayout.SOUTH);
        loginFrame.add(messageLabel, BorderLayout.NORTH);

        loginFrame.setVisible(true);
    }

    private void showMainWindow(String login, String role) {
        JFrame mainFrame = new JFrame("Aplikacja");
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setSize(500, 400);
        mainFrame.setLocationRelativeTo(null);

        JMenuBar menuBar = new JMenuBar();

        JMenu salesMenu = new JMenu("Sprzedaż");
        JMenu reportsMenu = new JMenu("Raporty");
        JMenu userManagementMenu = new JMenu("Zarządzanie Użytkownikami");

        menuBar.add(salesMenu);
        menuBar.add(reportsMenu);

        if (role.equals("Admin")) {
            menuBar.add(userManagementMenu);
        }

        if (role.equals("User")) {
            reportsMenu.setEnabled(false);
        }

        mainFrame.setJMenuBar(menuBar);

        JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel statusLabel = new JLabel("Zalogowano jako: " + login + " | Rola: " + role);
        statusPanel.add(statusLabel);

        mainFrame.add(statusPanel, BorderLayout.SOUTH);

        mainFrame.setVisible(true);
    }
}