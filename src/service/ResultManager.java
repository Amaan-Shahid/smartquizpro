package service;

import model.Result;
import utils.FileHandler;

import java.time.LocalDate;
import java.util.ArrayList;

public class ResultManager {

    private static final String PATH =
            "src/data/results.dat";

    private static ArrayList<Result> results =
            new ArrayList<>();

    static {

        Object obj =
                FileHandler.loadObject(PATH);

        if(obj != null) {

            results =
                    (ArrayList<Result>) obj;
        }
    }

    public static void addResult(
            Result result) {

        results.add(result);

        save();
    }

    public static ArrayList<Result> getResults() {

        return results;
    }

    public static void save() {

        FileHandler.saveObject(
                results,
                PATH
        );
    }

    // ====================================
    // REAL TIME ANALYTICS
    // ====================================

    public static int[] getLastFiveDaysAttempts() {

        int[] attempts =
                new int[5];

        LocalDate today =
                LocalDate.now();

        for(Result r : results) {

            LocalDate resultDate =
                    r.getDate();

            long diff =
                    today.toEpochDay()
                    - resultDate.toEpochDay();

            if(diff >= 0 && diff < 5) {

                attempts[(int) diff]++;
            }
        }

        return attempts;
    }
}