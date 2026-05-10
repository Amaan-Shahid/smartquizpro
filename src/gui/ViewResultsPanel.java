package gui;

import model.Result;
import service.ResultManager;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;

public class ViewResultsPanel extends JPanel {

    public ViewResultsPanel() {

        setLayout(new BorderLayout());

        setBackground(
                new Color(245,247,250)
        );

        initialize();
    }

    private void initialize() {

        JLabel heading =
                new JLabel(
                        "Quiz Results",
                        SwingConstants.CENTER
                );

        heading.setFont(
                new Font("SansSerif",
                        Font.BOLD,
                        40)
        );

        heading.setForeground(
                new Color(3,32,67)
        );

        heading.setBorder(
                BorderFactory.createEmptyBorder(
                        30,
                        0,
                        20,
                        0
                )
        );

        add(heading,
                BorderLayout.NORTH);

        String[] columns = {

                "Student",
                "Quiz",
                "Score",
                "Remark"
        };

        DefaultTableModel model =
                new DefaultTableModel(columns,0);

        for(Result r :
                ResultManager.getResults()) {

            model.addRow(new Object[]{

                    r.getStudentName(),
                    r.getQuizName(),
                    r.getScore(),
                    r.getRemark()
            });
        }

        JTable table =
                new JTable(model);

        table.setRowHeight(42);

        table.setFont(
                new Font("SansSerif",
                        Font.PLAIN,
                        18)
        );

        JTableHeader header =
                table.getTableHeader();

        header.setFont(
                new Font("SansSerif",
                        Font.BOLD,
                        18)
        );

        header.setBackground(
                new Color(3,32,67)
        );

        header.setForeground(Color.WHITE);

        JScrollPane pane =
                new JScrollPane(table);

        pane.getVerticalScrollBar()
                .setUnitIncrement(16);

        pane.setBorder(
                BorderFactory.createEmptyBorder(
                        20,
                        40,
                        40,
                        40
                )
        );

        add(pane,
                BorderLayout.CENTER);
    }
}