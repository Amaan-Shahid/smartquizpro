package utils;

import java.awt.*;

public class Theme {

    // =====================================
    // CURRENT ACTIVE COLORS
    // =====================================

    public static Color BACKGROUND =
            new Color(245,247,250);

    public static Color SIDEBAR =
            new Color(3,32,67);

    public static Color PRIMARY =
            new Color(3,32,67);

    public static Color TEXT =
            Color.WHITE;

    // =====================================
    // CHANGE THEME
    // =====================================

    public static void setTheme(
            String theme) {

        switch (theme) {

            // =========================
            // NAVY BLUE
            // =========================

            case "Navy Blue":

                BACKGROUND =
                        new Color(245,247,250);

                SIDEBAR =
                        new Color(3,32,67);

                PRIMARY =
                        new Color(3,32,67);

                TEXT =
                        Color.WHITE;

                break;

            // =========================
            // WHITE
            // =========================

            case "White":

                BACKGROUND =
                        Color.WHITE;

                SIDEBAR =
                        new Color(230,230,230);

                PRIMARY =
                        new Color(90,90,90);

                TEXT =
                        Color.BLACK;

                break;

            // =========================
            // ORANGE
            // =========================

            case "Orange":

                BACKGROUND =
                        new Color(255,248,240);

                SIDEBAR =
                        new Color(230,126,34);

                PRIMARY =
                        new Color(230,126,34);

                TEXT =
                        Color.WHITE;

                break;

            // =========================
            // GREEN
            // =========================

            case "Green":

                BACKGROUND =
                        new Color(240,255,245);

                SIDEBAR =
                        new Color(39,174,96);

                PRIMARY =
                        new Color(39,174,96);

                TEXT =
                        Color.WHITE;

                break;

            // =========================
            // GRAY
            // =========================

            case "Gray":

                BACKGROUND =
                        new Color(245,245,245);

                SIDEBAR =
                        new Color(52,73,94);

                PRIMARY =
                        new Color(52,73,94);

                TEXT =
                        Color.WHITE;

                break;
        }
    }

    // =====================================
    // FONTS
    // =====================================

    public static Font titleFont() {

        return new Font(
                "SansSerif",
                Font.BOLD,
                30
        );
    }

    public static Font normalFont() {

        return new Font(
                "SansSerif",
                Font.PLAIN,
                18
        );
    }

    public static Font buttonFont() {

        return new Font(
                "SansSerif",
                Font.BOLD,
                16
        );
    }
}