package gui;

import model.Question;
import model.Quiz;
import model.Result;
import service.ResultManager;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.ArrayList;

public class QuizScreen extends JFrame {

    private Quiz quiz;
    private String username;

    private int currentQuestion = 0;
    private int score = 0;

    private JLabel nameLabel;
    private JLabel progressLabel;
    private JLabel questionLabel;

    private JPanel optionPanel;

    private JRadioButton[] options;

    private ButtonGroup group;

    private JButton actionButton;

    private ArrayList<Question> questions;

    public QuizScreen(String username,
                      Quiz quiz) {

        this.username = username;

        this.quiz = quiz;

        questions = quiz.getQuestions();

        setTitle("Quiz Dashboard");

        setSize(1400,800);

        setResizable(false);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initialize();

        loadQuestion();

        setVisible(true);
    }

    private void initialize() {

        JPanel mainPanel =
                new JPanel();

        mainPanel.setBackground(
                new Color(245,247,250)
        );

        mainPanel.setLayout(null);

        add(mainPanel);

        // =========================
        // TOP BAR
        // =========================

        JPanel topBar =
                new JPanel();

        topBar.setLayout(null);

        topBar.setBackground(
                new Color(3,32,67)
        );

        topBar.setBounds(0,0,1400,90);

        mainPanel.add(topBar);

        JLabel title =
                new JLabel("SMART QUIZ PRO");

        title.setFont(
                new Font("SansSerif",
                        Font.BOLD,
                        28)
        );

        title.setForeground(Color.WHITE);

        title.setBounds(40,25,400,40);

        topBar.add(title);

        nameLabel =
                new JLabel(
                        "Student: " + username
                );

        nameLabel.setFont(
                new Font("SansSerif",
                        Font.BOLD,
                        20)
        );

        nameLabel.setForeground(Color.WHITE);

        nameLabel.setBounds(980,30,300,30);

        topBar.add(nameLabel);

        // =========================
        // QUIZ CARD
        // =========================

        JPanel quizCard =
                new JPanel();

        quizCard.setLayout(null);

        quizCard.setBackground(Color.WHITE);

        quizCard.setBounds(180,140,1000,520);

        quizCard.setBorder(
                new CompoundBorder(
                        new LineBorder(
                                new Color(220,220,220),
                                2,
                                true
                        ),
                        new EmptyBorder(
                                20,
                                20,
                                20,
                                20
                        )
                )
        );

        mainPanel.add(quizCard);

        // PROGRESS
        progressLabel =
                new JLabel();

        progressLabel.setFont(
                new Font("SansSerif",
                        Font.BOLD,
                        20)
        );

        progressLabel.setForeground(
                new Color(3,32,67)
        );

        progressLabel.setBounds(50,30,300,30);

        quizCard.add(progressLabel);

        // QUESTION
        questionLabel =
                new JLabel();

        questionLabel.setFont(
                new Font("SansSerif",
                        Font.BOLD,
                        28)
        );

        questionLabel.setForeground(
                new Color(40,40,40)
        );

        questionLabel.setBounds(50,100,850,50);

        quizCard.add(questionLabel);

        // OPTIONS PANEL
        optionPanel =
                new JPanel();

        optionPanel.setLayout(
                new GridLayout(4,1,0,25)
        );

        optionPanel.setBackground(Color.WHITE);

        optionPanel.setBounds(50,200,900,220);

        quizCard.add(optionPanel);

        options = new JRadioButton[4];

        group = new ButtonGroup();

        for(int i=0;i<4;i++) {

            options[i] =
                    new JRadioButton();

            options[i].setFont(
                    new Font("SansSerif",
                            Font.PLAIN,
                            20)
            );

            options[i].setBackground(
                    new Color(245,247,250)
            );

            options[i].setFocusPainted(false);

            options[i].setBorderPainted(false);

            options[i].setCursor(
                    new Cursor(Cursor.HAND_CURSOR)
            );

            options[i].setBorder(
                    new CompoundBorder(
                            new LineBorder(
                                    new Color(200,200,200),
                                    2,
                                    true
                            ),
                            new EmptyBorder(
                                    15,
                                    20,
                                    15,
                                    20
                            )
                    )
            );

            group.add(options[i]);

            optionPanel.add(options[i]);
        }

        // ACTION BUTTON
        actionButton =
                new JButton("Next");

        actionButton.setFont(
                new Font("SansSerif",
                        Font.BOLD,
                        22)
        );

        actionButton.setBackground(
                new Color(3,32,67)
        );

        actionButton.setForeground(Color.WHITE);

        actionButton.setFocusPainted(false);

        actionButton.setBorder(
                new LineBorder(
                        new Color(3,32,67),
                        2,
                        true
                )
        );

        actionButton.setBounds(380,700,300,55);

        actionButton.addActionListener(e -> {

            handleAnswer();
        });

        mainPanel.add(actionButton);
    }

    private void loadQuestion() {

        group.clearSelection();

        Question q =
                questions.get(currentQuestion);

        progressLabel.setText(
                "Question "
                        + (currentQuestion + 1)
                        + " of "
                        + questions.size()
        );

        questionLabel.setText(
                q.getQuestionText()
        );

        String[] ops =
                q.getOptions();

        for(int i=0;i<4;i++) {

            options[i].setText(ops[i]);
        }

        // LAST QUESTION
        if(currentQuestion ==
                questions.size() - 1) {

            actionButton.setText("Submit Quiz");

        } else {

            actionButton.setText("Next");
        }
    }

    private void handleAnswer() {

        boolean answered = false;

        for(int i=0;i<4;i++) {

            if(options[i].isSelected()) {

                answered = true;

                if(questions.get(currentQuestion)
                        .isCorrect(i)) {

                    score++;
                }
            }
        }

        if(!answered) {

            JOptionPane.showMessageDialog(this,
                    "Please select an option");

            return;
        }

        currentQuestion++;

        if(currentQuestion < questions.size()) {

            loadQuestion();

        } else {

            finishQuiz();
        }
    }

    private void finishQuiz() {

        String remark;

        if(score == questions.size()) {

            remark = "Outstanding Performance";

        } else if(score >= 3) {

            remark = "Very Good";

        } else {

            remark = "Needs Improvement";
        }

        Result result =
                new Result(
                        username,
                        quiz.getQuizName(),
                        score,
                        remark
                );

        ResultManager.addResult(result);

        dispose();

        new ResultScreen(
                username,
                score,
                questions.size(),
                remark
        );
    }
}