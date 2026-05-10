package model;

import java.io.Serializable;
import java.util.ArrayList;

public class Quiz implements Serializable {

    private String quizName;

    private String category;

    private ArrayList<Question> questions;

    public Quiz(String quizName,
                String category) {

        this.quizName = quizName;

        this.category = category;

        questions = new ArrayList<>();
    }

    public String getQuizName() {

        return quizName;
    }

    public String getCategory() {

        return category;
    }

    public ArrayList<Question> getQuestions() {

        return questions;
    }

    public void addQuestion(
            Question question) {

        questions.add(question);
    }

    @Override
    public String toString() {

        return quizName + " (" + category + ")";
    }
}