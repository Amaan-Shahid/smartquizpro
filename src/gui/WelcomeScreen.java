package gui;

import model.Quiz;
import service.QuizManager;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.plaf.basic.BasicComboBoxUI;
import java.awt.*;
import java.util.ArrayList;

public class WelcomeScreen extends JFrame {

    private JTextField nameField;
    private JComboBox<Quiz> quizCombo;

    public WelcomeScreen() {

        setTitle("Smart Quiz Pro");

        setSize(1400,800);

        setResizable(false);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        initialize();

        setVisible(true);
    }

    private void initialize() {

        JPanel mainPanel =
                new JPanel();

        mainPanel.setLayout(new BorderLayout());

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

        // LOGO
        JLabel logo =
                new JLabel("🎓");

        logo.setFont(
                new Font("SansSerif",
                        Font.PLAIN,
                        120)
        );

        logo.setForeground(Color.WHITE);

        logo.setBounds(210,130,200,140);

        leftPanel.add(logo);

        // TITLE
        JLabel title1 =
                new JLabel("SMART QUIZ");

        title1.setFont(
                new Font("SansSerif",
                        Font.BOLD,
                        48)
        );

        title1.setForeground(Color.WHITE);

        title1.setBounds(90,330,400,60);

        leftPanel.add(title1);

        JLabel title2 =
                new JLabel("PRO");

        title2.setFont(
                new Font("SansSerif",
                        Font.BOLD,
                        60)
        );

        title2.setForeground(
                new Color(0,200,255)
        );

        title2.setBounds(200,400,200,70);

        leftPanel.add(title2);

        // TAGLINE
        JLabel tagline =
                new JLabel(
                        "Challenge Your Knowledge"
                );

        tagline.setFont(
                new Font("SansSerif",
                        Font.PLAIN,
                        24)
        );

        tagline.setForeground(Color.WHITE);

        tagline.setBounds(120,560,350,40);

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

        // WELCOME
        JLabel welcome =
                new JLabel("Welcome To");

        welcome.setFont(
                new Font("SansSerif",
                        Font.PLAIN,
                        40)
        );

        welcome.setForeground(
                new Color(3,32,67)
        );

        welcome.setBounds(330,90,350,50);

        rightPanel.add(welcome);

        // HEADING
        JLabel heading =
                new JLabel("Smart Quiz Pro");

        heading.setFont(
                new Font("SansSerif",
                        Font.BOLD,
                        64)
        );

        heading.setForeground(
                new Color(3,32,67)
        );

        heading.setBounds(160,150,700,70);

        rightPanel.add(heading);

        // SUBTITLE
        JLabel subtitle =
                new JLabel(
                        "Learn. Challenge. Grow."
                );

        subtitle.setFont(
                new Font("SansSerif",
                        Font.PLAIN,
                        28)
        );

        subtitle.setForeground(Color.GRAY);

        subtitle.setBounds(280,240,400,40);

        rightPanel.add(subtitle);

        // =========================
        // NAME FIELD
        // =========================

        nameField =
                new JTextField();

        styleField(nameField);

        nameField.setBounds(210,360,500,60);

        nameField.setToolTipText(
                "Enter Your Name"
        );

        rightPanel.add(nameField);

        // =========================
        // QUIZ COMBOBOX
        // =========================

        ArrayList<Quiz> quizzes =
                QuizManager.getQuizzes();

        quizCombo =
                new JComboBox<>(
                        quizzes.toArray(new Quiz[0])
                );

        quizCombo.setFont(
                new Font("SansSerif",
                        Font.PLAIN,
                        20)
        );

        quizCombo.setBounds(210,450,500,60);

        quizCombo.setBackground(Color.WHITE);

        quizCombo.setForeground(
                new Color(3,32,67)
        );

        quizCombo.setFocusable(false);

        quizCombo.setBorder(
                new CompoundBorder(
                        new LineBorder(
                                new Color(180,180,180),
                                2,
                                true
                        ),
                        new EmptyBorder(
                                5,
                                15,
                                5,
                                15
                        )
                )
        );

        // CUSTOM DROPDOWN UI
        quizCombo.setUI(
                new BasicComboBoxUI() {

                    @Override
                    protected JButton createArrowButton() {

                        JButton button =
                                new JButton("▼");

                        button.setBorder(null);

                        button.setBackground(Color.WHITE);

                        button.setForeground(
                                new Color(3,32,67)
                        );

                        button.setFocusPainted(false);

                        button.setFont(
                                new Font("SansSerif",
                                        Font.BOLD,
                                        16)
                        );

                        return button;
                    }
                }
        );

        rightPanel.add(quizCombo);

        // =========================
        // START BUTTON
        // =========================

        JButton startBtn =
                createPrimaryButton(
                        "Start Quiz"
                );

        startBtn.setBounds(210,560,500,65);

        startBtn.addActionListener(e -> {

            String name =
                    nameField.getText();

            Quiz selectedQuiz =
                    (Quiz) quizCombo.getSelectedItem();

            if(name.trim().isEmpty()) {

                JOptionPane.showMessageDialog(this,
                        "Please enter your name");

                return;
            }

            dispose();

            new QuizScreen(name,
                    selectedQuiz);
        });

        rightPanel.add(startBtn);

        // =========================
        // ADMIN BUTTON
        // =========================

        JButton adminBtn =
                createSecondaryButton(
                        "Admin Login"
                );

        adminBtn.setBounds(210,650,500,65);

        adminBtn.addActionListener(e -> {

            dispose();

            new AdminLogin();
        });

        rightPanel.add(adminBtn);

        // ADD PANELS
        mainPanel.add(leftPanel,
                BorderLayout.WEST);

        mainPanel.add(rightPanel,
                BorderLayout.CENTER);
    }

    // =========================
    // FIELD DESIGN
    // =========================

    private void styleField(JTextField field) {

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

    // =========================
    // PRIMARY BUTTON
    // =========================

    private JButton createPrimaryButton(
            String text) {

        JButton btn =
                new JButton(text);

        btn.setFont(
                new Font("SansSerif",
                        Font.BOLD,
                        22)
        );

        btn.setBackground(
                new Color(3,32,67)
        );

        btn.setForeground(Color.WHITE);

        btn.setFocusPainted(false);

        btn.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        btn.setBorder(
                new LineBorder(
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
                new JButton(text);

        btn.setFont(
                new Font("SansSerif",
                        Font.BOLD,
                        22)
        );

        btn.setBackground(Color.WHITE);

        btn.setForeground(
                new Color(3,32,67)
        );

        btn.setFocusPainted(false);

        btn.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        btn.setBorder(
                new LineBorder(
                        new Color(3,32,67),
                        2,
                        true
                )
        );

        return btn;
    }
}