package service;

import model.Question;
import model.Quiz;
import utils.FileHandler;

import java.util.ArrayList;

public class QuizManager {

    private static final String PATH =
            "data/quizzes.dat";

    private static ArrayList<Quiz> quizzes =
            new ArrayList<>();

    static {

        Object obj =
                FileHandler.loadObject(PATH);

        if(obj != null) {

            quizzes =
                    (ArrayList<Quiz>) obj;

        } else {

            loadDefaultQuizzes();
        }
    }

    public static void addQuiz(Quiz quiz) {

        quizzes.add(quiz);

        save();
    }

    public static void removeQuiz(
            Quiz quiz) {

        quizzes.remove(quiz);

        save();
    }

    public static ArrayList<Quiz> getQuizzes() {

        return quizzes;
    }

    public static void save() {

        FileHandler.saveObject(
                quizzes,
                PATH
        );
    }

    private static void loadDefaultQuizzes() {

        // =========================
        // OOP QUIZ
        // =========================

        Quiz oops =
                new Quiz(
                        "Object Oriented Programming",
                        "Programming"
                );

        oops.addQuestion(
                new Question(
                        "What does OOP stand for?",
                        new String[]{
                                "Object Oriented Programming",
                                "Ordered Organization Program",
                                "Object Operating Process",
                                "None"
                        },
                        0
                )
        );

        oops.addQuestion(
                new Question(
                        "Which is NOT pillar of OOP?",
                        new String[]{
                                "Encapsulation",
                                "Inheritance",
                                "Compilation",
                                "Polymorphism"
                        },
                        2
                )
        );

        oops.addQuestion(
                new Question(
                        "Which keyword is used for inheritance in Java?",
                        new String[]{
                                "this",
                                "super",
                                "extends",
                                "implements"
                        },
                        2
                )
        );

        oops.addQuestion(
                new Question(
                        "Which concept hides implementation?",
                        new String[]{
                                "Abstraction",
                                "Looping",
                                "Compilation",
                                "Arrays"
                        },
                        0
                )
        );

        oops.addQuestion(
                new Question(
                        "Which allows same method different behavior?",
                        new String[]{
                                "Inheritance",
                                "Polymorphism",
                                "Constructor",
                                "Variable"
                        },
                        1
                )
        );

        // =========================
        // ENGLISH QUIZ
        // =========================

        Quiz english =
                new Quiz(
                        "English Language",
                        "Language"
                );

        english.addQuestion(
                new Question(
                        "Choose correct spelling",
                        new String[]{
                                "Definately",
                                "Definitely",
                                "Definetly",
                                "Definatly"
                        },
                        1
                )
        );

        english.addQuestion(
                new Question(
                        "Synonym of Brilliant?",
                        new String[]{
                                "Dull",
                                "Bright",
                                "Weak",
                                "Slow"
                        },
                        1
                )
        );

        english.addQuestion(
                new Question(
                        "Antonym of Ancient?",
                        new String[]{
                                "Modern",
                                "Old",
                                "Classic",
                                "Historic"
                        },
                        0
                )
        );

        english.addQuestion(
                new Question(
                        "Choose proper sentence",
                        new String[]{
                                "He go to school",
                                "He goes to school",
                                "He going school",
                                "He gone school"
                        },
                        1
                )
        );

        english.addQuestion(
                new Question(
                        "Which is noun?",
                        new String[]{
                                "Run",
                                "Beautiful",
                                "Table",
                                "Quickly"
                        },
                        2
                )
        );

        quizzes.add(oops);

        quizzes.add(english);

        save();
    }
}