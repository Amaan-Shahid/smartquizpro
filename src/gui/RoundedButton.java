package gui;

import javax.swing.*;
import java.awt.*;

public class RoundedButton extends JButton {

    public RoundedButton(String text) {

        super(text);

        setContentAreaFilled(false);

        setFocusPainted(false);

        setBorderPainted(false);

        setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );
    }

    @Override
    protected void paintComponent(Graphics g) {

        Graphics2D g2 =
                (Graphics2D) g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        g2.setColor(getBackground());

        g2.fillRoundRect(
                0,
                0,
                getWidth(),
                getHeight(),
                28,
                28
        );

        super.paintComponent(g2);

        g2.dispose();
    }
}