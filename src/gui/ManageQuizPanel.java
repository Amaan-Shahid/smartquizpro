package gui;

import model.Quiz;
import service.QuizManager;

import javax.swing.*;
import java.awt.*;

public class ManageQuizPanel extends JPanel {

    private DefaultListModel<Quiz> model;

    public ManageQuizPanel() {

        setLayout(null);

        setBackground(
                new Color(245,247,250)
        );

        JLabel heading =
                new JLabel("Manage Quizzes");

        heading.setFont(
                new Font("SansSerif",
                        Font.BOLD,
                        38)
        );

        heading.setBounds(50,40,400,50);

        add(heading);

        model =
                new DefaultListModel<>();

        refreshList();

        JList<Quiz> quizList =
                new JList<>(model);

        quizList.setFont(
                new Font("SansSerif",
                        Font.PLAIN,
                        20)
        );

        JScrollPane pane =
                new JScrollPane(quizList);

        pane.setBounds(50,120,700,350);

        add(pane);

        JButton removeBtn =
                new RoundedButton(
                        "Remove Selected Quiz"
                );

        removeBtn.setBounds(50,520,300,55);

        removeBtn.setBackground(
                new Color(192,57,43)
        );

        removeBtn.setForeground(Color.WHITE);

        removeBtn.setFont(
                new Font("SansSerif",
                        Font.BOLD,
                        20)
        );

        removeBtn.addActionListener(e -> {

            Quiz selected =
                    quizList.getSelectedValue();

            if(selected == null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Select a quiz first."
                );

                return;
            }

            QuizManager.removeQuiz(selected);

            refreshList();

            JOptionPane.showMessageDialog(
                    this,
                    "Quiz Removed Successfully"
            );
        });

        add(removeBtn);
    }

    private void refreshList() {

        model.clear();

        for(Quiz q :
                QuizManager.getQuizzes()) {

            model.addElement(q);
        }
    }
}