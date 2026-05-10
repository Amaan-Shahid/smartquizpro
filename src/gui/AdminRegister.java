package gui;

import model.Admin;
import service.AuthManager;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class AdminRegister extends JFrame {

    private JTextField fullNameField;
    private JTextField emailField;
    private JTextField phoneField;
    private JTextField usernameField;
    private JPasswordField passwordField;

    public AdminRegister() {

        setTitle("Register Admin");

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

            new AdminLogin();
        });

        leftPanel.add(backBtn);

        // =========================
        // LOGO
        // =========================

        JLabel logo =
                new JLabel("👨‍💻");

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
                new JLabel("CREATE");

        title1.setFont(
                new Font("SansSerif",
                        Font.BOLD,
                        56)
        );

        title1.setForeground(Color.WHITE);

        title1.setBounds(120,330,320,60);

        leftPanel.add(title1);

        JLabel title2 =
                new JLabel("ADMIN");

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
                        "Create Secure Admin Access"
                );

        tagline.setFont(
                new Font("SansSerif",
                        Font.PLAIN,
                        22)
        );

        tagline.setForeground(Color.WHITE);

        tagline.setBounds(80,560,420,40);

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
                new JLabel("Register Admin");

        heading.setFont(
                new Font("SansSerif",
                        Font.BOLD,
                        48)
        );

        heading.setForeground(
                new Color(3,32,67)
        );

        heading.setBounds(220,40,500,60);

        rightPanel.add(heading);

        int y = 140;

        // FULL NAME

        fullNameField =
                addField(
                        "Full Name",
                        rightPanel,
                        y
                );

        y += 100;

        // EMAIL

        emailField =
                addField(
                        "Email",
                        rightPanel,
                        y
                );

        y += 100;

        // PHONE

        phoneField =
                addField(
                        "Phone Number",
                        rightPanel,
                        y
                );

        y += 100;

        // USERNAME

        usernameField =
                addField(
                        "Username",
                        rightPanel,
                        y
                );

        y += 100;

        // PASSWORD LABEL

        JLabel passLabel =
                createLabel("Password");

        passLabel.setBounds(220,y,200,30);

        rightPanel.add(passLabel);

        // PASSWORD FIELD

        passwordField =
                new JPasswordField();

        styleField(passwordField);

        passwordField.setBounds(220,y+40,500,55);

        rightPanel.add(passwordField);

        // =========================
        // REGISTER BUTTON
        // =========================

        JButton registerBtn =
                new RoundedButton(
                        "Create Admin"
                );

        registerBtn.setBounds(220,680,500,55);

        registerBtn.setBackground(
                new Color(3,32,67)
        );

        registerBtn.setForeground(Color.WHITE);

        registerBtn.setFont(
                new Font("SansSerif",
                        Font.BOLD,
                        22)
        );

        registerBtn.setBorder(
                BorderFactory.createLineBorder(
                        new Color(3,32,67),
                        2,
                        true
                )
        );

        // =========================
        // VALIDATIONS
        // =========================

        registerBtn.addActionListener(e -> {

            String fullName =
                    fullNameField.getText().trim();

            String email =
                    emailField.getText().trim();

            String phone =
                    phoneField.getText().trim();

            String username =
                    usernameField.getText().trim();

            String password =
                    new String(
                            passwordField.getPassword()
                    );

            StringBuilder errors =
                    new StringBuilder();

            // =========================
            // EMPTY FIELD VALIDATION
            // =========================

            if(fullName.isEmpty()) {

                errors.append(
                        "• Full Name is required\n"
                );
            }

            if(email.isEmpty()) {

                errors.append(
                        "• Email is required\n"
                );
            }

            if(phone.isEmpty()) {

                errors.append(
                        "• Phone Number is required\n"
                );
            }

            if(username.isEmpty()) {

                errors.append(
                        "• Username is required\n"
                );
            }

            if(password.isEmpty()) {

                errors.append(
                        "• Password is required\n"
                );
            }

            // =========================
            // EMAIL VALIDATION
            // =========================

            if(!email.isEmpty()
                    &&
                    !email.matches(
                            "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {

                errors.append(
                        "• Enter valid email address\n"
                );
            }

            // =========================
            // PHONE VALIDATION
            // =========================

            if(!phone.isEmpty()
                    &&
                    !phone.matches("\\d{11}")) {

                errors.append(
                        "• Phone number must contain exactly 11 digits\n"
                );
            }

            // =========================
            // USERNAME VALIDATION
            // =========================

            if(!username.isEmpty()
                    &&
                    !username.equals(
                            username.toLowerCase())) {

                errors.append(
                        "• Username must contain only small letters\n"
                );
            }

            // =========================
            // PASSWORD VALIDATION
            // =========================

            boolean hasUpper =
                    password.matches(".*[A-Z].*");

            boolean hasLower =
                    password.matches(".*[a-z].*");

            boolean hasDigit =
                    password.matches(".*\\d.*");

            boolean hasSpecial =
                    password.matches(
                            ".*[!@#$%^&*()].*"
                    );

            if(!password.isEmpty()) {

                if(password.length() < 8) {

                    errors.append(
                            "• Password must contain at least 8 characters\n"
                    );
                }

                if(!hasUpper) {

                    errors.append(
                            "• Password must contain one uppercase letter\n"
                    );
                }

                if(!hasLower) {

                    errors.append(
                            "• Password must contain one lowercase letter\n"
                    );
                }

                if(!hasDigit) {

                    errors.append(
                            "• Password must contain one number\n"
                    );
                }

                if(!hasSpecial) {

                    errors.append(
                            "• Password must contain one special character\n"
                    );
                }
            }

            // =========================
            // SHOW ERRORS
            // =========================

            if(errors.length() > 0) {

                JOptionPane.showMessageDialog(
                        this,
                        errors.toString(),
                        "Validation Errors",
                        JOptionPane.ERROR_MESSAGE
                );

                return;
            }

            // =========================
            // SUCCESS MESSAGE
            // =========================

            JOptionPane.showMessageDialog(
                    this,
                    """
All validations passed successfully.

Admin account is ready to be created.
""",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            // =========================
            // CREATE ADMIN
            // =========================

            Admin admin =
                    new Admin(
                            username,
                            password
                    );

            AuthManager.registerAdmin(admin);

            JOptionPane.showMessageDialog(
                    this,
                    "Admin Created Successfully"
            );

            dispose();

            new AdminLogin();
        });

        rightPanel.add(registerBtn);

        // ADD PANELS

        mainPanel.add(leftPanel,
                BorderLayout.WEST);

        mainPanel.add(rightPanel,
                BorderLayout.CENTER);
    }

    // =========================
    // FIELD METHOD
    // =========================

    private JTextField addField(
            String text,
            JPanel panel,
            int y) {

        JLabel label =
                createLabel(text);

        label.setBounds(220,y,200,30);

        panel.add(label);

        JTextField field =
                new JTextField();

        styleField(field);

        field.setBounds(220,y+40,500,55);

        panel.add(field);

        return field;
    }

    // =========================
    // LABEL DESIGN
    // =========================

    private JLabel createLabel(
            String text) {

        JLabel label =
                new JLabel(text);

        label.setFont(
                new Font("SansSerif",
                        Font.BOLD,
                        20)
        );

        label.setForeground(
                new Color(3,32,67)
        );

        return label;
    }

    // =========================
    // FIELD DESIGN
    // =========================

    private void styleField(
            JTextField field) {

        field.setFont(
                new Font("SansSerif",
                        Font.PLAIN,
                        20)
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
}