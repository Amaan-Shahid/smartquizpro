package gui;

import model.Quiz;
import service.QuizManager;
import service.ResultManager;
import utils.Theme;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class AdminDashboard extends JFrame {

        private CardLayout cardLayout;

        private JPanel contentPanel;

        public AdminDashboard() {

                setTitle("Admin Dashboard");

                setSize(1400, 800);

                setResizable(false);

                setLocationRelativeTo(null);

                setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

                initialize();

                setVisible(true);
        }

        private void initialize() {

                JPanel mainPanel = new JPanel(new BorderLayout());

                add(mainPanel);

                // ====================================
                // SIDEBAR
                // ====================================

                JPanel sidebar = new JPanel();

                sidebar.setPreferredSize(
                                new Dimension(300, 800));

                sidebar.setBackground(
                                Theme.SIDEBAR);

                sidebar.setLayout(null);

                JLabel logo = new JLabel("SMART QUIZ");

                logo.setForeground(
                                Theme.TEXT);

                logo.setFont(
                                new Font(
                                                "SansSerif",
                                                Font.BOLD,
                                                34));

                logo.setBounds(
                                35,
                                50,
                                260,
                                40);

                sidebar.add(logo);

                JLabel sub = new JLabel("Admin Workspace");

                sub.setForeground(
                                new Color(220, 220, 220));

                sub.setFont(
                                new Font(
                                                "SansSerif",
                                                Font.PLAIN,
                                                18));

                sub.setBounds(
                                35,
                                95,
                                250,
                                30);

                sidebar.add(sub);

                JButton dashboardBtn = createSidebarButton(
                                "🏠   Dashboard");

                dashboardBtn.setBounds(
                                20,
                                180,
                                250,
                                55);

                sidebar.add(dashboardBtn);

                JButton addQuizBtn = createSidebarButton(
                                "➕   Add Quiz");

                addQuizBtn.setBounds(
                                20,
                                255,
                                250,
                                55);

                sidebar.add(addQuizBtn);

                JButton manageQuizBtn = createSidebarButton(
                                "🛠   Manage Quiz");

                manageQuizBtn.setBounds(
                                20,
                                330,
                                250,
                                55);

                sidebar.add(manageQuizBtn);

                JButton resultsBtn = createSidebarButton(
                                "📊   Results");

                resultsBtn.setBounds(
                                20,
                                405,
                                250,
                                55);

                sidebar.add(resultsBtn);

                JButton analyticsBtn = createSidebarButton(
                                "📈   Analytics");

                analyticsBtn.setBounds(
                                20,
                                480,
                                250,
                                55);

                sidebar.add(analyticsBtn);

                JButton settingsBtn = createSidebarButton(
                                "⚙   Settings");

                settingsBtn.setBounds(
                                20,
                                555,
                                250,
                                55);

                sidebar.add(settingsBtn);

                JButton logoutBtn = createSidebarButton(
                                "🚪   Logout");

                logoutBtn.setBounds(
                                20,
                                680,
                                250,
                                55);

                sidebar.add(logoutBtn);

                // ====================================
                // CONTENT PANEL
                // ====================================

                contentPanel = new JPanel();

                cardLayout = new CardLayout();

                contentPanel.setLayout(cardLayout);

                contentPanel.add(
                                createDashboardPanel(),
                                "HOME");

                contentPanel.add(
                                new AddQuizPanel(),
                                "ADD");

                contentPanel.add(
                                new ManageQuizPanel(),
                                "MANAGE");

                contentPanel.add(
                                new ViewResultsPanel(),
                                "RESULTS");

                contentPanel.add(
                                createAnalyticsPanel(),
                                "ANALYTICS");

                contentPanel.add(
                                createSettingsPanel(),
                                "SETTINGS");

                // ====================================
                // BUTTON ACTIONS
                // ====================================

                dashboardBtn.addActionListener(e -> refreshPanel(
                                createDashboardPanel(),
                                "HOME"));

                addQuizBtn.addActionListener(e -> refreshPanel(
                                new AddQuizPanel(),
                                "ADD"));

                manageQuizBtn.addActionListener(e -> refreshPanel(
                                new ManageQuizPanel(),
                                "MANAGE"));

                resultsBtn.addActionListener(e -> refreshPanel(
                                new ViewResultsPanel(),
                                "RESULTS"));

                analyticsBtn.addActionListener(e -> refreshPanel(
                                createAnalyticsPanel(),
                                "ANALYTICS"));

                settingsBtn.addActionListener(e -> refreshPanel(
                                createSettingsPanel(),
                                "SETTINGS"));

                logoutBtn.addActionListener(e -> {

                        dispose();

                        new WelcomeScreen();
                });

                mainPanel.add(
                                sidebar,
                                BorderLayout.WEST);

                mainPanel.add(
                                contentPanel,
                                BorderLayout.CENTER);
        }

        // ====================================
        // DASHBOARD PANEL
        // ====================================

        private JPanel createDashboardPanel() {

                JPanel panel = new JPanel();

                panel.setLayout(null);

                panel.setBackground(
                                Theme.BACKGROUND);

                JLabel heading = new JLabel("Dashboard Overview");

                heading.setFont(
                                new Font(
                                                "SansSerif",
                                                Font.BOLD,
                                                42));

                heading.setForeground(
                                Theme.PRIMARY);

                heading.setBounds(
                                50,
                                40,
                                600,
                                50);

                panel.add(heading);

                // ====================================
                // QUIZ CARD
                // ====================================

                JPanel quizCard = createCard(
                                "📚 Quiz Library",
                                50,
                                150);

                JTextArea categoryArea = new JTextArea();

                categoryArea.setEditable(false);

                categoryArea.setBackground(Color.WHITE);

                categoryArea.setFont(
                                new Font(
                                                "SansSerif",
                                                Font.PLAIN,
                                                16));

                StringBuilder builder = new StringBuilder();

                for (Quiz q : QuizManager.getQuizzes()) {

                        builder.append("• ")
                                        .append(q.getQuizName())
                                        .append("\n\n");
                }

                categoryArea.setText(
                                builder.toString());

                categoryArea.setBounds(
                                20,
                                70,
                                240,
                                130);

                quizCard.add(categoryArea);

                panel.add(quizCard);

                // ====================================
                // ATTEMPT CARD
                // ====================================

                JPanel attemptCard = createCard(
                                "🎯 Quiz Attempts",
                                380,
                                150);

                JLabel attempts = new JLabel(
                                String.valueOf(
                                                ResultManager
                                                                .getResults()
                                                                .size()));

                attempts.setFont(
                                new Font(
                                                "SansSerif",
                                                Font.BOLD,
                                                70));

                attempts.setForeground(
                                Theme.PRIMARY);

                attempts.setBounds(
                                95,
                                70,
                                150,
                                80);

                attemptCard.add(attempts);

                JLabel total = new JLabel("Total Attempts");

                total.setFont(
                                new Font(
                                                "SansSerif",
                                                Font.PLAIN,
                                                20));

                total.setForeground(Color.GRAY);

                total.setBounds(
                                55,
                                160,
                                200,
                                30);

                attemptCard.add(total);

                panel.add(attemptCard);

                // ====================================
                // PERFORMANCE CARD
                // ====================================

                JPanel performanceCard = createCard(
                                "🏆 Performance",
                                710,
                                150);

                JLabel excellent = new JLabel("Excellent");

                excellent.setFont(
                                new Font(
                                                "SansSerif",
                                                Font.BOLD,
                                                36));

                excellent.setForeground(
                                new Color(39, 174, 96));

                excellent.setBounds(
                                40,
                                90,
                                220,
                                45);

                performanceCard.add(excellent);

                JLabel running = new JLabel("Running Smoothly");

                running.setFont(
                                new Font(
                                                "SansSerif",
                                                Font.PLAIN,
                                                20));

                running.setForeground(Color.GRAY);

                running.setBounds(
                                40,
                                150,
                                220,
                                30);

                performanceCard.add(running);

                panel.add(performanceCard);

                return panel;
        }

        // ====================================
        // ANALYTICS PANEL
        // ====================================

        private JPanel createAnalyticsPanel() {

                JPanel panel = new JPanel();

                panel.setLayout(null);

                panel.setBackground(
                                Theme.BACKGROUND);

                JLabel heading = new JLabel("Quiz Attempts Analytics");

                heading.setFont(
                                new Font(
                                                "SansSerif",
                                                Font.BOLD,
                                                40));

                heading.setForeground(
                                Theme.PRIMARY);

                heading.setBounds(
                                50,
                                40,
                                600,
                                50);

                panel.add(heading);

                JPanel card = new JPanel() {

                        @Override
                        protected void paintComponent(Graphics g) {

                                super.paintComponent(g);

                                Graphics2D g2 = (Graphics2D) g;

                                g2.setRenderingHint(
                                                RenderingHints.KEY_ANTIALIASING,
                                                RenderingHints.VALUE_ANTIALIAS_ON);

                                int[] attempts = ResultManager
                                                .getLastFiveDaysAttempts();

                                String[] days = {

                                                "Today",
                                                "Yesterday",
                                                "2 Days Ago",
                                                "3 Days Ago",
                                                "4 Days Ago"
                                };

                                int startX = 90;

                                int baseY = 420;

                                int width = 80;

                                int spacing = 70;

                                g2.setColor(Color.GRAY);

                                g2.drawLine(
                                                70,
                                                420,
                                                760,
                                                420);

                                g2.drawLine(
                                                70,
                                                100,
                                                70,
                                                420);

                                for (int i = 0; i < attempts.length; i++) {

                                        int height = attempts[i] * 40;

                                        int x = startX + (i * (width + spacing));

                                        int y = baseY - height;

                                        g2.setColor(
                                                        Theme.PRIMARY);

                                        g2.fillRoundRect(
                                                        x,
                                                        y,
                                                        width,
                                                        height,
                                                        25,
                                                        25);

                                        g2.setColor(Color.BLACK);

                                        g2.setFont(
                                                        new Font(
                                                                        "SansSerif",
                                                                        Font.BOLD,
                                                                        18));

                                        g2.drawString(
                                                        String.valueOf(
                                                                        attempts[i]),
                                                        x + 32,
                                                        y - 10);

                                        g2.setFont(
                                                        new Font(
                                                                        "SansSerif",
                                                                        Font.PLAIN,
                                                                        14));

                                        g2.drawString(
                                                        days[i],
                                                        x - 5,
                                                        450);
                                }
                        }
                };

                card.setLayout(null);

                card.setBackground(Color.WHITE);

                card.setBounds(
                                60,
                                130,
                                860,
                                500);

                card.setBorder(
                                new CompoundBorder(
                                                new LineBorder(
                                                                new Color(220, 220, 220),
                                                                2,
                                                                true),
                                                new EmptyBorder(
                                                                20,
                                                                20,
                                                                20,
                                                                20)));

                panel.add(card);

                JLabel title = new JLabel(
                                "Daily Quiz Attempts");

                title.setFont(
                                new Font(
                                                "SansSerif",
                                                Font.BOLD,
                                                28));

                title.setForeground(
                                Theme.PRIMARY);

                title.setBounds(
                                30,
                                20,
                                400,
                                40);

                card.add(title);

                JLabel sub = new JLabel(
                                "Performance report for the last 5 days");

                sub.setFont(
                                new Font(
                                                "SansSerif",
                                                Font.PLAIN,
                                                16));

                sub.setForeground(Color.GRAY);

                sub.setBounds(
                                32,
                                58,
                                350,
                                25);

                card.add(sub);

                return panel;
        }

        // ====================================
        // SETTINGS PANEL
        // ====================================

        private JPanel createSettingsPanel() {

                JPanel panel = new JPanel();

                panel.setLayout(null);

                panel.setBackground(
                                Theme.BACKGROUND);

                JLabel heading = new JLabel("Theme Settings");

                heading.setFont(
                                new Font(
                                                "SansSerif",
                                                Font.BOLD,
                                                42));

                heading.setForeground(
                                Theme.PRIMARY);

                heading.setBounds(
                                60,
                                40,
                                500,
                                50);

                panel.add(heading);

                JPanel card = new JPanel();

                card.setLayout(null);

                card.setBackground(Color.WHITE);

                card.setBounds(
                                70,
                                130,
                                850,
                                520);

                card.setBorder(
                                new CompoundBorder(
                                                new LineBorder(
                                                                new Color(220, 220, 220),
                                                                2,
                                                                true),
                                                new EmptyBorder(
                                                                20,
                                                                20,
                                                                20,
                                                                20)));

                panel.add(card);

                JLabel cardTitle = new JLabel(
                                "Choose Your Dashboard Theme");

                cardTitle.setFont(
                                new Font(
                                                "SansSerif",
                                                Font.BOLD,
                                                28));

                cardTitle.setForeground(
                                Theme.PRIMARY);

                cardTitle.setBounds(
                                40,
                                30,
                                450,
                                40);

                card.add(cardTitle);

                JLabel sub = new JLabel(
                                "Customize your admin workspace");

                sub.setFont(
                                new Font(
                                                "SansSerif",
                                                Font.PLAIN,
                                                17));

                sub.setForeground(Color.GRAY);

                sub.setBounds(
                                40,
                                75,
                                400,
                                25);

                card.add(sub);

                JPanel navy = createThemeCircle(
                                new Color(3, 32, 67));

                navy.setBounds(50, 140, 55, 55);

                card.add(navy);

                JPanel white = createThemeCircle(
                                new Color(230, 230, 230));

                white.setBounds(130, 140, 55, 55);

                card.add(white);

                JPanel orange = createThemeCircle(
                                new Color(230, 126, 34));

                orange.setBounds(210, 140, 55, 55);

                card.add(orange);

                JPanel green = createThemeCircle(
                                new Color(39, 174, 96));

                green.setBounds(290, 140, 55, 55);

                card.add(green);

                JPanel gray = createThemeCircle(
                                new Color(52, 73, 94));

                gray.setBounds(370, 140, 55, 55);

                card.add(gray);

                JLabel select = new JLabel("Select Theme");

                select.setFont(
                                new Font(
                                                "SansSerif",
                                                Font.BOLD,
                                                20));

                select.setForeground(
                                Theme.PRIMARY);

                select.setBounds(
                                45,
                                250,
                                200,
                                30);

                card.add(select);

                String[] themes = {

                                "Navy Blue",
                                "White",
                                "Orange",
                                "Green",
                                "Gray"
                };

                JComboBox<String> themeBox = new JComboBox<>(themes);

                themeBox.setBounds(
                                45,
                                295,
                                380,
                                55);

                themeBox.setFont(
                                new Font(
                                                "SansSerif",
                                                Font.PLAIN,
                                                18));

                card.add(themeBox);

                // ====================================
                // APPLY BUTTON
                // ====================================

                JButton applyBtn = new RoundedButton(
                                "Apply Theme");

                applyBtn.setBounds(
                                45,
                                390,
                                260,
                                60);

                applyBtn.setBackground(
                                Theme.PRIMARY);

                applyBtn.setForeground(
                                Theme.TEXT);

                applyBtn.setFont(
                                new Font(
                                                "SansSerif",
                                                Font.BOLD,
                                                20));

                applyBtn.addActionListener(e -> {

                        String selectedTheme =
                                        (String) themeBox.getSelectedItem();

                        Theme.setTheme(
                                        selectedTheme);

                        dispose();

                        new AdminDashboard();
                });

                card.add(applyBtn);

                // ====================================
                // DELETE ADMIN ACCOUNT BUTTON
                // ====================================

                JButton deleteBtn = new RoundedButton(
                                "Delete Admin Account");

                deleteBtn.setBounds(
                                330,
                                390,
                                320,
                                60);

                deleteBtn.setBackground(
                                new Color(220,53,69));

                deleteBtn.setForeground(Color.WHITE);

                deleteBtn.setFont(
                                new Font(
                                                "SansSerif",
                                                Font.BOLD,
                                                20));

                deleteBtn.addActionListener(e -> {

                        int confirm =
                                        JOptionPane.showConfirmDialog(
                                                        this,
                                                        """
Are you sure you want to delete admin account?

This action cannot be undone.
""",
                                                        "Delete Admin",
                                                        JOptionPane.YES_NO_OPTION
                                        );

                        if(confirm == JOptionPane.YES_OPTION) {

                                java.io.File file =
                                                new java.io.File(
                                                                "src/data/admin.dat"
                                                );

                                if(file.exists()) {

                                        file.delete();
                                }

                                JOptionPane.showMessageDialog(
                                                this,
                                                """
Admin account deleted successfully.

Please register again.
"""
                                );

                                dispose();

                                new WelcomeScreen();
                        }
                });

                card.add(deleteBtn);

                return panel;
        }

        // ====================================
        // CARD
        // ====================================

        private JPanel createCard(
                        String title,
                        int x,
                        int y) {

                JPanel card = new JPanel();

                card.setLayout(null);

                card.setBackground(Color.WHITE);

                card.setBounds(
                                x,
                                y,
                                280,
                                230);

                card.setBorder(
                                new CompoundBorder(
                                                new LineBorder(
                                                                new Color(220, 220, 220),
                                                                2,
                                                                true),
                                                new EmptyBorder(
                                                                20,
                                                                20,
                                                                20,
                                                                20)));

                JLabel label = new JLabel(title);

                label.setFont(
                                new Font(
                                                "SansSerif",
                                                Font.BOLD,
                                                24));

                label.setForeground(
                                Theme.PRIMARY);

                label.setBounds(
                                20,
                                20,
                                240,
                                35);

                card.add(label);

                return card;
        }

        // ====================================
        // THEME CIRCLE
        // ====================================

        private JPanel createThemeCircle(
                        Color color) {

                JPanel circle = new JPanel();

                circle.setBackground(color);

                circle.setBorder(
                                new LineBorder(
                                                Color.WHITE,
                                                3,
                                                true));

                return circle;
        }

        // ====================================
        // REFRESH
        // ====================================

        private void refreshPanel(
                        JPanel panel,
                        String name) {

                contentPanel.add(
                                panel,
                                name);

                cardLayout.show(
                                contentPanel,
                                name);
        }

        // ====================================
        // SIDEBAR BUTTON
        // ====================================

        private JButton createSidebarButton(
                        String text) {

                JButton btn = new RoundedButton(text);

                btn.setHorizontalAlignment(
                                SwingConstants.LEFT);

                btn.setFont(
                                new Font(
                                                "SansSerif",
                                                Font.BOLD,
                                                19));

                btn.setBackground(
                                Theme.SIDEBAR);

                btn.setForeground(
                                Theme.TEXT);

                btn.setBorder(
                                BorderFactory.createEmptyBorder(
                                                0,
                                                20,
                                                0,
                                                0));

                btn.setFocusPainted(false);

                return btn;
        }
}