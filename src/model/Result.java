package model;

import java.io.Serializable;
import java.time.LocalDate;

public class Result implements Serializable {

    private String studentName;

    private String quizName;

    private int score;

    private String remark;

    private LocalDate date;

    public Result(
            String studentName,
            String quizName,
            int score,
            String remark
    ) {

        this.studentName = studentName;

        this.quizName = quizName;

        this.score = score;

        this.remark = remark;

        this.date = LocalDate.now();
    }

    public String getStudentName() {

        return studentName;
    }

    public String getQuizName() {

        return quizName;
    }

    public int getScore() {

        return score;
    }

    public String getRemark() {

        return remark;
    }

    public LocalDate getDate() {

        return date;
    }
}