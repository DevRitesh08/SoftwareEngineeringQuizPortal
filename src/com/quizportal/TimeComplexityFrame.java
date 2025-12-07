package com.quizportal;

import javax.swing.*;
import java.awt.*;
import java.text.DecimalFormat;

@SuppressWarnings("serial")
public class TimeComplexityFrame extends JFrame {

    private JTextField inputNField;
    private JLabel resultO1;
    private JLabel resultOlogn;
    private JLabel resultOn;
    private JLabel resultOnlogn;
    private JLabel resultOn2;

    private DecimalFormat df = new DecimalFormat("#.##");

    public TimeComplexityFrame() {
        setTitle("Time Complexity Calculator");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(500, 380);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel card = new JPanel();
        card.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        JLabel heading = new JLabel("Time Complexity Calculator");
        heading.setFont(new Font("SansSerif", Font.BOLD, 22));
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(heading);

        card.add(Box.createVerticalStrut(10));

        JLabel info = new JLabel("Enter n and compare growth of different complexities:");
        info.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(info);

        card.add(Box.createVerticalStrut(10));

        JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        inputPanel.add(new JLabel("Enter n: "));
        inputNField = new JTextField(10);
        inputPanel.add(inputNField);

        JButton calcButton = new JButton("Calculate");
        calcButton.addActionListener(e -> calculate());
        inputPanel.add(calcButton);

        card.add(inputPanel);
        card.add(Box.createVerticalStrut(10));

        JPanel grid = new JPanel(new GridLayout(5, 2, 8, 8));
        grid.setBorder(BorderFactory.createTitledBorder("Values (unit cost = 1)"));

        grid.add(new JLabel("O(1):"));
        resultO1 = new JLabel("-");
        grid.add(resultO1);

        grid.add(new JLabel("O(log n) base 2:"));
        resultOlogn = new JLabel("-");
        grid.add(resultOlogn);

        grid.add(new JLabel("O(n):"));
        resultOn = new JLabel("-");
        grid.add(resultOn);

        grid.add(new JLabel("O(n log n):"));
        resultOnlogn = new JLabel("-");
        grid.add(resultOnlogn);

        grid.add(new JLabel("O(n²):"));
        resultOn2 = new JLabel("-");
        grid.add(resultOn2);

        card.add(grid);

        card.add(Box.createVerticalStrut(10));

        JLabel note = new JLabel("Note: Values show relative growth, not exact time.");
        note.setFont(new Font("SansSerif", Font.ITALIC, 11));
        note.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(note);

        add(card, BorderLayout.CENTER);
    }

    private void calculate() {
        String text = inputNField.getText().trim();
        if (text.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a value for n.", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        long n;
        try {
            n = Long.parseLong(text);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid integer for n.", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (n <= 0) {
            JOptionPane.showMessageDialog(this, "n should be greater than 0.", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        // O(1)
        double o1 = 1;

        // O(log n) base 2
        double ologn = Math.log(n) / Math.log(2);

        // O(n)
        double on = n;

        // O(n log n)
        double onlogn = n * (Math.log(n) / Math.log(2));

        // O(n^2)
        double on2 = (double) n * (double) n;

        resultO1.setText(df.format(o1));
        resultOlogn.setText(df.format(ologn));
        resultOn.setText(df.format(on));
        resultOnlogn.setText(df.format(onlogn));
        resultOn2.setText(df.format(on2));
    }
}
