package utils;

import javax.swing.*;
import java.awt.*;

public class AnimationUtil {

    public static void fadeIn(JFrame frame) {

        frame.setOpacity(0f);

        Timer timer = new Timer(40, null);

        timer.addActionListener(e -> {

            float opacity = frame.getOpacity();

            opacity += 0.05f;

            frame.setOpacity(Math.min(opacity,1f));

            if(opacity >= 1f) {
                timer.stop();
            }

        });

        timer.start();
    }
}