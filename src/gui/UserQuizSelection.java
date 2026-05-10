package gui;

import model.Quiz;
import service.QuizManager;

import javax.swing.*;
import java.awt.*;

public class UserQuizSelection extends JPanel {

    private JComboBox<Quiz> quizCombo;

    public UserQuizSelection() {

        setLayout(null);

        setBackground(
                new Color(245,247,250)
        );

        initialize();
    }

    private void initialize() {

        JLabel heading =
                new JLabel("Choose Quiz");

        heading.setFont(
                new Font("SansSerif",
                        Font.BOLD,
                        36)
        );

        heading.setForeground(
                new Color(3,32,67)
        );

        heading.setBounds(60,40,400,50);

        add(heading);

        JLabel label =
                new JLabel("Quiz Category");

        label.setFont(
                new Font("SansSerif",
                        Font.BOLD,
                        18)
        );

        label.setBounds(60,130,250,30);

        add(label);

        quizCombo =
                new JComboBox<>();

        refreshQuizList();

        quizCombo.setBounds(
                60,
                170,
                500,
                50
        );

        quizCombo.setFont(
                new Font("SansSerif",
                        Font.PLAIN,
                        18)
        );

        add(quizCombo);
    }

    public void refreshQuizList() {

        if(quizCombo == null) {

            return;
        }

        quizCombo.removeAllItems();

        for(Quiz q :
                QuizManager.getQuizzes()) {

            quizCombo.addItem(q);
        }
    }

    public Quiz getSelectedQuiz() {

        return (Quiz)
                quizCombo.getSelectedItem();
    }
}