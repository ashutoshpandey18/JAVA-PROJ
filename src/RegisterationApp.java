import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class RegisterationApp extends JFrame {

    private JTextField nameField, emailField, usernameField;
    private JPasswordField passwordField;
    private JButton registerButton;

    public RegisterationApp() {
        setTitle("User Registration");
        setSize(800, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setResizable(false);

        // ======= COLORS =======
        Color bgDark = new Color(15, 15, 20);        // main background
        Color gold = new Color(212, 175, 55);        // accent
        Color cardBg = new Color(25, 25, 35);

        // ======= LEFT PANEL : SIR INFO =======
        JPanel leftPanel = new JPanel();
        leftPanel.setBackground(bgDark);
        leftPanel.setPreferredSize(new Dimension(280, 450));
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));

        // load image (make sure assets/anil_sir.jpg exists)
        ImageIcon rawIcon = new ImageIcon("assets/anil_sir.jpg");
        Image scaled = rawIcon.getImage().getScaledInstance(180, 180, Image.SCALE_SMOOTH);
        JLabel photoLabel = new JLabel(new ImageIcon(scaled));
        photoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel nameLabel = new JLabel("Dr Anil Kumar Pandey");
        nameLabel.setForeground(gold);
        nameLabel.setFont(new Font("Serif", Font.BOLD, 20));
        nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitleLabel = new JLabel("Best Faculty of OOPs");
        subtitleLabel.setForeground(Color.LIGHT_GRAY);
        subtitleLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        leftPanel.add(Box.createVerticalStrut(40));
        leftPanel.add(photoLabel);
        leftPanel.add(Box.createVerticalStrut(20));
        leftPanel.add(nameLabel);
        leftPanel.add(Box.createVerticalStrut(5));
        leftPanel.add(subtitleLabel);
        leftPanel.add(Box.createVerticalGlue());

        // ======= RIGHT PANEL : FORM =======
        JPanel rightPanel = new JPanel();
        rightPanel.setBackground(bgDark);
        rightPanel.setLayout(new GridBagLayout());

        JPanel formCard = new JPanel();
        formCard.setBackground(cardBg);
        formCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(gold, 1),
                BorderFactory.createEmptyBorder(20, 25, 25, 25)
        ));
        formCard.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;

        JLabel title = new JLabel("Create Account");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        formCard.add(title, gbc);

        gbc.gridwidth = 1;
        gbc.gridy++;

        JLabel lbl1 = createLabel("Name:", gold);
        formCard.add(lbl1, gbc);

        gbc.gridx = 1;
        nameField = createTextField();
        formCard.add(nameField, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        JLabel lbl2 = createLabel("Email:", gold);
        formCard.add(lbl2, gbc);

        gbc.gridx = 1;
        emailField = createTextField();
        formCard.add(emailField, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        JLabel lbl3 = createLabel("Username:", gold);
        formCard.add(lbl3, gbc);

        gbc.gridx = 1;
        usernameField = createTextField();
        formCard.add(usernameField, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        JLabel lbl4 = createLabel("Password:", gold);
        formCard.add(lbl4, gbc);

        gbc.gridx = 1;
        passwordField = new JPasswordField(18);
        passwordField.setBackground(new Color(35, 35, 45));
        passwordField.setForeground(Color.WHITE);
        passwordField.setCaretColor(Color.WHITE);
        passwordField.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        formCard.add(passwordField, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;

        registerButton = new JButton("Register");
        registerButton.setPreferredSize(new Dimension(140, 38));
        registerButton.setBackground(gold);
        registerButton.setForeground(Color.BLACK);
        registerButton.setFocusPainted(false);
        registerButton.setFont(new Font("SansSerif", Font.BOLD, 16));
        registerButton.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        // simple hover effect
        registerButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                registerButton.setBackground(gold.brighter());
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                registerButton.setBackground(gold);
            }
        });

        formCard.add(registerButton, gbc);

        rightPanel.add(formCard);

        add(leftPanel, BorderLayout.WEST);
        add(rightPanel, BorderLayout.CENTER);

        // ======= BUTTON ACTION =======
        registerButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                registerUser();
            }
        });

        getContentPane().setBackground(bgDark);
        setVisible(true);
    }

    // helper for labels
    private JLabel createLabel(String text, Color color) {
        JLabel lbl = new JLabel(text);
        lbl.setForeground(color);
        lbl.setFont(new Font("SansSerif", Font.PLAIN, 14));
        return lbl;
    }

    // helper for text fields
    private JTextField createTextField() {
        JTextField tf = new JTextField(18);
        tf.setBackground(new Color(35, 35, 45));
        tf.setForeground(Color.WHITE);
        tf.setCaretColor(Color.WHITE);
        tf.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        return tf;
    }

    private void registerUser() {
        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String username = usernameField.getText().trim();
        String password = String.valueOf(passwordField.getPassword()).trim();

        if (name.isEmpty() || email.isEmpty() || username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required!", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            // TODO: put your real MySQL password instead of YOUR_PASSWORD_HERE
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/userdb?autoReconnect=true&useSSL=false",
                "root",
                "63870352887992028671"
            );

            String sql = "INSERT INTO users (name, email, username, password) VALUES (?, ?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, name);
            pst.setString(2, email);
            pst.setString(3, username);
            pst.setString(4, password);

            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Registration Successful!");

            // clear fields after success
            nameField.setText("");
            emailField.setText("");
            usernameField.setText("");
            passwordField.setText("");

            con.close();
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        // optional: nicer default look
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> new RegisterationApp());
    }
}
