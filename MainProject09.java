package mainproject09;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.text.DecimalFormat;
import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

/** A professional GUI calculator created with Java Swing. */
public class MainProject09 extends JFrame {
    // Dark Color Hunt palette: #2F2FE4, #162E93, #1A1953 and #080616.
    private static final Color NAVY = new Color(22, 46, 147);       // #162E93
    private static final Color BLUE = new Color(47, 47, 228);       // #2F2FE4
    private static final Color LIGHT_BLUE = new Color(26, 25, 83);  // #1A1953
    private static final Color BACKGROUND = new Color(8, 6, 22);    // #080616
    private static final Color WHITE = Color.WHITE;

    private final JTextField display = new JTextField("0");
    private final JLabel status = new JLabel("Ready", SwingConstants.RIGHT);
    private final DefaultListModel<String> history = new DefaultListModel<String>();
    private final DecimalFormat decimalFormat = new DecimalFormat("0.##########");
    private double firstNumber;
    private double memory;
    private String operator = "";
    private boolean freshInput = true;

    public MainProject09() {
        setTitle("Smart Calculator - Nisha's Project");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(12, 12));
        getContentPane().setBackground(BACKGROUND);
        add(createHeader(), BorderLayout.NORTH);
        add(createCalculatorPanel(), BorderLayout.CENTER);
        add(createHistoryPanel(), BorderLayout.EAST);
    }

    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(NAVY);
        header.setBorder(BorderFactory.createEmptyBorder(14, 22, 14, 22));

        JLabel title = new JLabel("CALCULATOR PRO");
        title.setFont(new Font("Arial", Font.BOLD, 25));
        title.setForeground(WHITE);
        header.add(title, BorderLayout.WEST);

        JLabel badge = new JLabel("ADVANCED  •  SCIENTIFIC  •  HISTORY");
        badge.setFont(new Font("Arial", Font.BOLD, 12));
        badge.setForeground(LIGHT_BLUE);
        header.add(badge, BorderLayout.EAST);
        return header;
    }

    private JPanel createCalculatorPanel() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(NAVY, 2),
                BorderFactory.createEmptyBorder(14, 14, 14, 14)));
        panel.setBackground(LIGHT_BLUE);
        panel.setOpaque(true);

        display.setFont(new Font("Arial", Font.BOLD, 30));
        display.setHorizontalAlignment(SwingConstants.RIGHT);
        display.setEditable(false);
        display.setBackground(BACKGROUND);
        display.setForeground(WHITE);
        display.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BLUE, 2),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)));
        panel.add(display, BorderLayout.NORTH);

        JPanel center = new JPanel(new BorderLayout(8, 8));
        center.setOpaque(false);
        JPanel scientific = new JPanel(new GridLayout(2, 4, 6, 6));
        scientific.setOpaque(false);
        String[] science = {"sin", "cos", "tan", "sqrt", "x^2", "C to F", "F to C", "%"};
        for (String text : science) scientific.add(button(text, NAVY));
        center.add(createSection("SCIENTIFIC TOOLS", scientific), BorderLayout.NORTH);

        // Numbers are grouped left; all operations and actions are grouped right.
        JPanel keypad = new JPanel(new BorderLayout(8, 0));
        keypad.setOpaque(false);
        JPanel numbers = new JPanel(new GridLayout(4, 3, 6, 6));
        numbers.setOpaque(false);
        String[] digitLabels = {"7", "8", "9", "4", "5", "6", "1", "2", "3", "0", "00", "."};
        for (String text : digitLabels) numbers.add(button(text, LIGHT_BLUE));
        keypad.add(createSection("NUMBER PAD", numbers), BorderLayout.CENTER);

        JPanel actions = new JPanel(new GridLayout(6, 2, 6, 6));
        actions.setPreferredSize(new java.awt.Dimension(170, 0));
        actions.setOpaque(false);
        String[] actionLabels = {"MC", "MR", "M+", "Back", "C", "+/-", "/", "*", "-", "+", "=", "Exit"};
        for (String text : actionLabels) {
            Color color = "=".equals(text) ? BLUE
                    : ("C".equals(text) || "Exit".equals(text) ? LIGHT_BLUE : NAVY);
            actions.add(button(text, color));
        }
        keypad.add(createSection("OPERATIONS", actions), BorderLayout.EAST);
        center.add(keypad, BorderLayout.CENTER);
        panel.add(center, BorderLayout.CENTER);

        status.setFont(new Font("Arial", Font.ITALIC, 13));
        status.setForeground(WHITE);
        panel.add(status, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel createSection(String title, JPanel body) {
        JPanel section = new JPanel(new BorderLayout(0, 5));
        section.setOpaque(false);
        JLabel label = new JLabel(title);
        label.setFont(new Font("Arial", Font.BOLD, 11));
        label.setForeground(LIGHT_BLUE);
        section.add(label, BorderLayout.NORTH);
        section.add(body, BorderLayout.CENTER);
        return section;
    }

    private JPanel createHistoryPanel() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setPreferredSize(new java.awt.Dimension(250, 0));
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(NAVY, 2),
                BorderFactory.createEmptyBorder(14, 14, 14, 14)));
        panel.setBackground(LIGHT_BLUE);
        panel.setOpaque(true);
        JLabel title = new JLabel("Calculation History");
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setForeground(WHITE);
        panel.add(title, BorderLayout.NORTH);
        JList<String> list = new JList<String>(history);
        list.setFont(new Font("Arial", Font.PLAIN, 14));
        list.setBackground(LIGHT_BLUE);
        list.setForeground(WHITE);
        JScrollPane scrollPane = new JScrollPane(list);
        scrollPane.setBorder(BorderFactory.createLineBorder(NAVY, 1));
        panel.add(scrollPane, BorderLayout.CENTER);
        JButton clearHistory = button("Clear History", NAVY);
        clearHistory.addActionListener(e -> history.clear());
        panel.add(clearHistory, BorderLayout.SOUTH);
        return panel;
    }

    private JButton button(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setFocusPainted(false);
        button.setBackground(color);
        button.setForeground(WHITE);
        button.setBorder(BorderFactory.createEmptyBorder(8, 6, 8, 6));
        button.addActionListener(e -> handle(text));
        return button;
    }

    private void handle(String key) {
        if (key.matches("[0-9]+") || ".".equals(key)) { append(key); return; }
        if (key.equals("+") || key.equals("-") || key.equals("*") || key.equals("/")) { setOperator(key); return; }
        if ("=".equals(key)) { calculate(); return; }
        if ("C".equals(key)) { display.setText("0"); operator = ""; freshInput = true; status.setText("Cleared"); return; }
        if ("Back".equals(key)) { String s = display.getText(); display.setText(s.length() > 1 ? s.substring(0, s.length() - 1) : "0"); return; }
        if ("+/-".equals(key)) { display.setText(format(-value())); return; }
        if ("MC".equals(key)) { memory = 0; status.setText("Memory cleared"); return; }
        if ("MR".equals(key)) { display.setText(format(memory)); freshInput = true; status.setText("Memory recalled"); return; }
        if ("M+".equals(key)) { memory += value(); status.setText("Memory: " + format(memory)); return; }
        if ("Exit".equals(key)) { dispose(); return; }
        if ("%".equals(key)) { unary("%", value() / 100); return; }
        if ("sqrt".equals(key)) { if (value() < 0) error("Square root needs a positive number"); else unary("sqrt", Math.sqrt(value())); return; }
        if ("x^2".equals(key)) { unary("x^2", value() * value()); return; }
        if ("sin".equals(key)) { unary("sin", Math.sin(Math.toRadians(value()))); return; }
        if ("cos".equals(key)) { unary("cos", Math.cos(Math.toRadians(value()))); return; }
        if ("tan".equals(key)) { unary("tan", Math.tan(Math.toRadians(value()))); return; }
        if ("C to F".equals(key)) { unary("C to F", value() * 9 / 5 + 32); return; }
        if ("F to C".equals(key)) { unary("F to C", (value() - 32) * 5 / 9); }
    }

    private void append(String text) {
        if (freshInput) { display.setText(".".equals(text) ? "0." : text); freshInput = false; }
        else if (!(".".equals(text) && display.getText().contains("."))) display.setText(display.getText() + text);
    }

    private void setOperator(String next) {
        if (!operator.isEmpty() && !freshInput) calculate();
        firstNumber = value(); operator = next; freshInput = true;
        status.setText(format(firstNumber) + " " + operator);
    }

    private void calculate() {
        if (operator.isEmpty() || freshInput) return;
        double second = value();
        double answer;
        if ("+".equals(operator)) answer = firstNumber + second;
        else if ("-".equals(operator)) answer = firstNumber - second;
        else if ("*".equals(operator)) answer = firstNumber * second;
        else { if (second == 0) { error("Cannot divide by zero"); return; } answer = firstNumber / second; }
        history.addElement(format(firstNumber) + " " + operator + " " + format(second) + " = " + format(answer));
        display.setText(format(answer)); status.setText("Result saved to history");
        operator = ""; freshInput = true;
    }

    private void unary(String name, double answer) {
        history.addElement(name + "(" + format(value()) + ") = " + format(answer));
        display.setText(format(answer)); freshInput = true; status.setText("Result saved to history");
    }

    private double value() { try { return Double.parseDouble(display.getText()); } catch (NumberFormatException e) { return 0; } }
    private String format(double number) { return decimalFormat.format(number); }
    private void error(String message) { status.setText(message); display.setText("0"); freshInput = true; operator = ""; }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainProject09().setVisible(true));
    }
}
