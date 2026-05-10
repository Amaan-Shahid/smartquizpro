package gui;

import model.Question;
import model.Quiz;
import service.QuizManager;
import utils.Theme;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.ArrayList;

public class AddQuizPanel extends JPanel {

    private JTextField quizNameField;
    private JTextField categoryField;

    private JTextField questionField;

    private JTextField option1Field;
    private JTextField option2Field;
    private JTextField option3Field;
    private JTextField option4Field;

    private JTextField correctField;

    private JTextArea previewArea;

    private Quiz currentQuiz;

    public AddQuizPanel() {

        setLayout(new BorderLayout());

        setBackground(
                new Color(245,247,250)
        );

        initialize();
    }

    private void initialize() {

        JPanel content =
                new JPanel();

        content.setLayout(null);

        content.setPreferredSize(
                new Dimension(1050,1200)
        );

        content.setBackground(
                new Color(245,247,250)
        );

        JLabel heading =
                new JLabel("Create New Quiz");

        heading.setFont(
                new Font("SansSerif",
                        Font.BOLD,
                        40)
        );

        heading.setForeground(
                Theme.PRIMARY
        );

        heading.setBounds(50,30,500,50);

        content.add(heading);

        int y = 120;

        quizNameField =
                createField(
                        content,
                        "Quiz Name",
                        y
                );

        y += 100;

        categoryField =
                createField(
                        content,
                        "Quiz Category",
                        y
                );

        y += 100;

        questionField =
                createField(
                        content,
                        "Question",
                        y
                );

        y += 100;

        option1Field =
                createField(
                        content,
                        "Option 1",
                        y
                );

        y += 100;

        option2Field =
                createField(
                        content,
                        "Option 2",
                        y
                );

        y += 100;

        option3Field =
                createField(
                        content,
                        "Option 3",
                        y
                );

        y += 100;

        option4Field =
                createField(
                        content,
                        "Option 4",
                        y
                );

        y += 100;

        correctField =
                createField(
                        content,
                        "Correct Option Index (0-3)",
                        y
                );

        JButton addQuestionBtn =
                createButton(
                        "Add Question",
                        Theme.PRIMARY
                );

        addQuestionBtn.setBounds(
                70,
                950,
                250,
                55
        );

        content.add(addQuestionBtn);

        JButton saveBtn =
                createButton(
                        "Save Quiz",
                        new Color(39,174,96)
                );

        saveBtn.setBounds(
                370,
                950,
                250,
                55
        );

        content.add(saveBtn);

        previewArea =
                new JTextArea();

        previewArea.setEditable(false);

        previewArea.setFont(
                new Font("SansSerif",
                        Font.PLAIN,
                        16)
        );

        JScrollPane previewPane =
                new JScrollPane(previewArea);

        previewPane.setBounds(
                700,
                120,
                300,
                500
        );

        content.add(previewPane);

        // =========================
        // ADD QUESTION
        // =========================

        addQuestionBtn.addActionListener(e -> {

            try {

                if(currentQuiz == null) {

                    currentQuiz =
                            new Quiz(
                                    quizNameField.getText(),
                                    categoryField.getText()
                            );
                }

                ArrayList<String> options =
                        new ArrayList<>();

                options.add(option1Field.getText());

                options.add(option2Field.getText());

                options.add(option3Field.getText());

                options.add(option4Field.getText());

                int correct =
                        Integer.parseInt(
                                correctField.getText()
                        );

                Question q =
                        new Question(
                                questionField.getText(),
                                options.toArray(new String[0]),
                                correct
                        );

                currentQuiz.addQuestion(q);

                previewArea.append(
                        "✔ "
                        + questionField.getText()
                        + "\n\n"
                );

                clearFields();

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid Data"
                );
            }
        });

        // =========================
        // SAVE QUIZ
        // =========================

        saveBtn.addActionListener(e -> {

            if(currentQuiz == null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Add Question First"
                );

                return;
            }

            QuizManager.addQuiz(currentQuiz);

            JOptionPane.showMessageDialog(
                    this,
                    "Quiz Saved Successfully"
            );

            currentQuiz = null;

            previewArea.setText("");

            quizNameField.setText("");

            categoryField.setText("");
        });

        JScrollPane mainScroll =
                new JScrollPane(content);

        mainScroll.getVerticalScrollBar()
                .setUnitIncrement(16);

        add(mainScroll,
                BorderLayout.CENTER);
    }

    private JTextField createField(
            JPanel panel,
            String text,
            int y) {

        JLabel label =
                new JLabel(text);

        label.setFont(
                new Font("SansSerif",
                        Font.BOLD,
                        18)
        );

        label.setBounds(
                70,
                y,
                300,
                30
        );

        panel.add(label);

        JTextField field =
                new JTextField();

        field.setFont(
                new Font("SansSerif",
                        Font.PLAIN,
                        17)
        );

        field.setBounds(
                70,
                y + 35,
                550,
                50
        );

        field.setBorder(
                new CompoundBorder(
                        new LineBorder(
                                new Color(200,200,200),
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

        panel.add(field);

        return field;
    }

    private JButton createButton(
            String text,
            Color color) {

        JButton btn =
                new RoundedButton(text);

        btn.setBackground(color);

        btn.setForeground(Color.WHITE);

        btn.setFont(
                new Font("SansSerif",
                        Font.BOLD,
                        18)
        );

        return btn;
    }

    private void clearFields() {

        questionField.setText("");

        option1Field.setText("");

        option2Field.setText("");

        option3Field.setText("");

        option4Field.setText("");

        correctField.setText("");
    }
}