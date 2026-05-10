package gui;

import service.AuthManager;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class AdminLogin extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;

    public AdminLogin() {

        setTitle("Admin Login");

        setSize(1400,800);

        setResizable(false);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initialize();

        setVisible(true);
    }

    private void initialize() {

        JPanel mainPanel =
                new JPanel(new BorderLayout());

        add(mainPanel);

        // =========================
        // LEFT PANEL
        // =========================

        JPanel leftPanel =
                new JPanel();

        leftPanel.setPreferredSize(
                new Dimension(560,800)
        );

        leftPanel.setBackground(
                new Color(3,32,67)
        );

        leftPanel.setLayout(null);

        // =========================
        // BACK BUTTON
        // =========================

        JButton backBtn =
                new RoundedButton("← Back");

        backBtn.setBounds(35,35,160,50);

        backBtn.setBackground(
                new Color(3,32,67)
        );

        backBtn.setForeground(Color.WHITE);

        backBtn.setFont(
                new Font("SansSerif",
                        Font.BOLD,
                        18)
        );

        backBtn.setBorder(
                BorderFactory.createLineBorder(
                        Color.WHITE,
                        2,
                        true
                )
        );

        backBtn.addActionListener(e -> {

            dispose();

            new WelcomeScreen();
        });

        leftPanel.add(backBtn);

        // =========================
        // LOGO
        // =========================

        JLabel logo =
                new JLabel("🛡");

        logo.setFont(
                new Font("SansSerif",
                        Font.PLAIN,
                        120)
        );

        logo.setForeground(Color.WHITE);

        logo.setBounds(210,130,200,140);

        leftPanel.add(logo);

        // =========================
        // TITLE
        // =========================

        JLabel title1 =
                new JLabel("ADMIN");

        title1.setFont(
                new Font("SansSerif",
                        Font.BOLD,
                        56)
        );

        title1.setForeground(Color.WHITE);

        title1.setBounds(140,330,300,60);

        leftPanel.add(title1);

        JLabel title2 =
                new JLabel("PORTAL");

        title2.setFont(
                new Font("SansSerif",
                        Font.BOLD,
                        60)
        );

        title2.setForeground(
                new Color(0,200,255)
        );

        title2.setBounds(120,400,320,70);

        leftPanel.add(title2);

        JLabel tagline =
                new JLabel(
                        "Manage Everything Efficiently"
                );

        tagline.setFont(
                new Font("SansSerif",
                        Font.PLAIN,
                        22)
        );

        tagline.setForeground(Color.WHITE);

        tagline.setBounds(70,560,420,40);

        leftPanel.add(tagline);

        // =========================
        // RIGHT PANEL
        // =========================

        JPanel rightPanel =
                new JPanel();

        rightPanel.setBackground(
                new Color(245,247,250)
        );

        rightPanel.setLayout(null);

        JLabel heading =
                new JLabel("Admin Login");

        heading.setFont(
                new Font("SansSerif",
                        Font.BOLD,
                        54)
        );

        heading.setForeground(
                new Color(3,32,67)
        );

        heading.setBounds(250,100,450,70);

        rightPanel.add(heading);

        JLabel subtitle =
                new JLabel(
                        "Access Your Dashboard"
                );

        subtitle.setFont(
                new Font("SansSerif",
                        Font.PLAIN,
                        24)
        );

        subtitle.setForeground(Color.GRAY);

        subtitle.setBounds(290,180,350,40);

        rightPanel.add(subtitle);

        // =========================
        // USERNAME LABEL
        // =========================

        JLabel userLabel =
                new JLabel("Username");

        userLabel.setFont(
                new Font("SansSerif",
                        Font.BOLD,
                        20)
        );

        userLabel.setForeground(
                new Color(3,32,67)
        );

        userLabel.setBounds(220,280,200,30);

        rightPanel.add(userLabel);

        // =========================
        // USERNAME FIELD
        // =========================

        usernameField =
                new JTextField();

        styleField(usernameField);

        usernameField.setBounds(220,320,500,60);

        rightPanel.add(usernameField);

        // =========================
        // PASSWORD LABEL
        // =========================

        JLabel passLabel =
                new JLabel("Password");

        passLabel.setFont(
                new Font("SansSerif",
                        Font.BOLD,
                        20)
        );

        passLabel.setForeground(
                new Color(3,32,67)
        );

        passLabel.setBounds(220,420,200,30);

        rightPanel.add(passLabel);

        // =========================
        // PASSWORD FIELD
        // =========================

        passwordField =
                new JPasswordField();

        styleField(passwordField);

        passwordField.setBounds(220,460,500,60);

        rightPanel.add(passwordField);

        // =========================
        // LOGIN BUTTON
        // =========================

        JButton loginBtn =
                createPrimaryButton(
                        "Login"
                );

        loginBtn.setBounds(220,570,500,60);

        loginBtn.addActionListener(e -> {

            String user =
                    usernameField
                            .getText()
                            .trim();

            String pass =
                    new String(
                            passwordField
                                    .getPassword()
                    );

            // =========================
            // VALIDATIONS
            // =========================

            if(user.isEmpty()
                    || pass.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please fill all fields.",
                        "Validation Error",
                        JOptionPane.ERROR_MESSAGE
                );

                return;
            }

            // =========================
            // LOGIN CHECK
            // =========================

            if(AuthManager.login(user,pass)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Login Successful!"
                );

                dispose();

                new AdminDashboard();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        """
Invalid Username or Password.

Please try again.
""",
                        "Login Failed",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });

        rightPanel.add(loginBtn);

        // =========================
        // REGISTER BUTTON
        // =========================

        JButton registerBtn =
                createSecondaryButton(
                        "Register Admin"
                );

        registerBtn.setBounds(220,650,500,60);

        // =========================
        // SINGLE ADMIN CHECK
        // =========================

        if(AuthManager.adminExists()) {

            registerBtn.setEnabled(false);

            registerBtn.setText(
                    "Admin Already Registered"
            );

            registerBtn.setBackground(
                    new Color(230,230,230)
            );

            registerBtn.setForeground(Color.GRAY);
        }

        registerBtn.addActionListener(e -> {

            if(AuthManager.adminExists()) {

                JOptionPane.showMessageDialog(
                        this,
                        """
Only one admin account is allowed.

Admin already exists.
""",
                        "Registration Blocked",
                        JOptionPane.ERROR_MESSAGE
                );

                return;
            }

            dispose();

            new AdminRegister();
        });

        rightPanel.add(registerBtn);

        // =========================
        // ADD PANELS
        // =========================

        mainPanel.add(
                leftPanel,
                BorderLayout.WEST
        );

        mainPanel.add(
                rightPanel,
                BorderLayout.CENTER
        );
    }

    // =========================
    // FIELD DESIGN
    // =========================

    private void styleField(
            JTextField field) {

        field.setFont(
                new Font("SansSerif",
                        Font.PLAIN,
                        22)
        );

        field.setBackground(Color.WHITE);

        field.setBorder(
                new CompoundBorder(
                        new LineBorder(
                                new Color(180,180,180),
                                2,
                                true
                        ),
                        new EmptyBorder(
                                10,
                                20,
                                10,
                                20
                        )
                )
        );
    }

    // =========================
    // PRIMARY BUTTON
    // =========================

    private JButton createPrimaryButton(
            String text) {

        JButton btn =
                new RoundedButton(text);

        btn.setFont(
                new Font("SansSerif",
                        Font.BOLD,
                        22)
        );

        btn.setBackground(
                new Color(3,32,67)
        );

        btn.setForeground(Color.WHITE);

        btn.setBorder(
                BorderFactory.createLineBorder(
                        new Color(3,32,67),
                        2,
                        true
                )
        );

        return btn;
    }

    // =========================
    // SECONDARY BUTTON
    // =========================

    private JButton createSecondaryButton(
            String text) {

        JButton btn =
                new RoundedButton(text);

        btn.setFont(
                new Font("SansSerif",
                        Font.BOLD,
                        22)
        );

        btn.setBackground(Color.WHITE);

        btn.setForeground(
                new Color(3,32,67)
        );

        btn.setBorder(
                BorderFactory.createLineBorder(
                        new Color(3,32,67),
                        2,
                        true
                )
        );

        return btn;
    }
}