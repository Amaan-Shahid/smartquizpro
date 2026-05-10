package gui;

import javax.swing.*;
import java.awt.*;

public class ResultScreen extends JFrame {

    public ResultScreen(String username,
                        int score,
                        int total,
                        String remark) {

        setTitle("Quiz Result");

        setSize(1400,800);

        setResizable(false);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initialize(username,
                score,
                total,
                remark);

        setVisible(true);
    }

    private void initialize(String username,
                            int score,
                            int total,
                            String remark) {

        JPanel mainPanel =
                new JPanel();

        mainPanel.setBackground(
                new Color(245,247,250)
        );

        mainPanel.setLayout(null);

        add(mainPanel);

        // TOP BAR
        JPanel topBar =
                new JPanel();

        topBar.setBackground(
                new Color(3,32,67)
        );

        topBar.setLayout(null);

        topBar.setBounds(0,0,1400,90);

        mainPanel.add(topBar);

        JLabel title =
                new JLabel("QUIZ RESULT");

        title.setForeground(Color.WHITE);

        title.setFont(
                new Font("SansSerif",
                        Font.BOLD,
                        30)
        );

        title.setBounds(40,25,400,40);

        topBar.add(title);

        JLabel userLabel =
                new JLabel(
                        "Student: " + username
                );

        userLabel.setForeground(Color.WHITE);

        userLabel.setFont(
                new Font("SansSerif",
                        Font.BOLD,
                        20)
        );

        userLabel.setBounds(980,30,300,30);

        topBar.add(userLabel);

        // RESULT CARD
        JPanel resultCard =
                new JPanel();

        resultCard.setLayout(null);

        resultCard.setBackground(Color.WHITE);

        resultCard.setBounds(350,170,700,420);

        resultCard.setBorder(
                BorderFactory.createLineBorder(
                        new Color(220,220,220),
                        2,
                        true
                )
        );

        mainPanel.add(resultCard);

        JLabel congrats =
                new JLabel("Quiz Completed!");

        congrats.setFont(
                new Font("SansSerif",
                        Font.BOLD,
                        38)
        );

        congrats.setForeground(
                new Color(3,32,67)
        );

        congrats.setBounds(180,50,400,50);

        resultCard.add(congrats);

        JLabel scoreLabel =
                new JLabel(
                        score + " / " + total,
                        SwingConstants.CENTER
                );

        scoreLabel.setFont(
                new Font("SansSerif",
                        Font.BOLD,
                        90)
        );

        scoreLabel.setForeground(
                new Color(0,170,220)
        );

        scoreLabel.setBounds(150,130,400,100);

        resultCard.add(scoreLabel);

        JLabel remarkLabel =
                new JLabel(
                        remark,
                        SwingConstants.CENTER
                );

        remarkLabel.setFont(
                new Font("SansSerif",
                        Font.BOLD,
                        30)
        );

        remarkLabel.setForeground(
                new Color(70,70,70)
        );

        remarkLabel.setBounds(150,260,400,50);

        resultCard.add(remarkLabel);

        JButton homeBtn =
                new JButton("Back To Home");

        homeBtn.setFont(
                new Font("SansSerif",
                        Font.BOLD,
                        22)
        );

        homeBtn.setBackground(
                new Color(3,32,67)
        );

        homeBtn.setForeground(Color.WHITE);

        homeBtn.setFocusPainted(false);

        homeBtn.setBounds(220,340,250,55);

        homeBtn.addActionListener(e -> {

            dispose();

            new WelcomeScreen();
        });

        resultCard.add(homeBtn);
    }
}