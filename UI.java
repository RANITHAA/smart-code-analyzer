import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.event.*;
import java.io.*;

public class UI {

    static JLabel statusBar;
    static JProgressBar healthBar;
    static JTextArea input;
    static JTextArea output;

    public static void main(String[] args) {

        JFrame frame = new JFrame("Mini IDE - Code Analyzer");
        frame.setSize(1200, 750);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        Color bg = new Color(25, 25, 25);
        Color panel = new Color(40, 40, 40);

        Font font = new Font("Consolas", Font.PLAIN, 14);

        frame.setLayout(new BorderLayout());

        // ===== TOOLBAR =====
        JToolBar toolbar = new JToolBar();
        toolbar.setFloatable(false);
        toolbar.setBackground(panel);

        JButton run = new JButton("Run");
        JButton analyze = new JButton("Analyze");
        JButton clear = new JButton("Clear");

        toolbar.add(run);
        toolbar.add(analyze);
        toolbar.add(clear);

        // ===== EDITOR =====
        input = new JTextArea();
        input.setFont(font);
        input.setBackground(bg);
        input.setForeground(Color.WHITE);
        input.setCaretColor(Color.WHITE);

        JScrollPane scroll = new JScrollPane(input);
        scroll.setRowHeaderView(new LineNumberView(input));

        // ===== OUTPUT =====
        output = new JTextArea();
        output.setEditable(false);
        output.setBackground(bg);
        output.setForeground(Color.GREEN);
        output.setFont(font);

        JScrollPane outScroll = new JScrollPane(output);
        outScroll.setBorder(new TitledBorder("Output"));

        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, scroll, outScroll);
        split.setDividerLocation(400);

        // ===== STATUS =====
        statusBar = new JLabel(" Ready");
        statusBar.setOpaque(true);
        statusBar.setBackground(panel);
        statusBar.setForeground(Color.WHITE);

        // ===== HEALTH BAR =====
        healthBar = new JProgressBar(0, 100);
        healthBar.setStringPainted(true);

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.add(healthBar, BorderLayout.CENTER);
        bottom.add(statusBar, BorderLayout.SOUTH);

        // ===== ACTIONS =====
        analyze.addActionListener(e -> runAnalysis());
        run.addActionListener(e -> runCode());

        clear.addActionListener(e -> {
            input.setText("");
            output.setText("");
            healthBar.setValue(0);
            healthBar.setString("");
            statusBar.setText(" Cleared");
        });

        input.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                statusBar.setText(" Typing...");
            }
        });

        frame.add(toolbar, BorderLayout.NORTH);
        frame.add(split, BorderLayout.CENTER);
        frame.add(bottom, BorderLayout.SOUTH);

        frame.setVisible(true);
    }

    // ===== ANALYSIS =====
    static void runAnalysis() {
        String code = input.getText();

        output.setText(analyzeCode(code));

        int score = calculateScore(code);
        healthBar.setValue(score);
        healthBar.setString("Code Health: " + score + "%");

        statusBar.setText(" Analysis Done");
    }

    static String analyzeCode(String code) {
        StringBuilder result = new StringBuilder();

        if (!code.contains(";"))
            result.append("Missing semicolon\n");
        if (code.length() < 20)
            result.append("Code too short\n");
        if (code.contains("int a"))
            result.append("Use meaningful variable names\n");
        if (code.contains("System.out.println"))
            result.append("Output statement detected\n");

        if (result.length() == 0)
            result.append("Code looks clean\n");

        return result.toString();
    }

    static int calculateScore(String code) {
        int score = 100;

        if (!code.contains(";"))
            score -= 20;
        if (code.length() < 20)
            score -= 30;
        if (code.contains("int a"))
            score -= 20;

        return Math.max(score, 0);
    }

    // ===== RUN JAVA CODE =====
    static void runCode() {
        try {
            String code = input.getText();

            FileWriter writer = new FileWriter("Temp.java");
            writer.write(code);
            writer.close();

            Process compile = Runtime.getRuntime().exec("javac Temp.java");
            compile.waitFor();

            BufferedReader err = new BufferedReader(
                    new InputStreamReader(compile.getErrorStream()));

            StringBuilder errors = new StringBuilder();
            String line;

            while ((line = err.readLine()) != null) {
                errors.append(line).append("\n");
            }

            if (errors.length() > 0) {
                output.setText("Compilation Error:\n" + errors);
                return;
            }

            Process run = Runtime.getRuntime().exec("java Temp");
            run.waitFor();

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(run.getInputStream()));

            StringBuilder result = new StringBuilder();

            while ((line = reader.readLine()) != null) {
                result.append(line).append("\n");
            }

            output.setText(result.toString());

        } catch (Exception e) {
            output.setText("Error: " + e.getMessage());
        }
    }
}

// ===== LINE NUMBERS =====
class LineNumberView extends JTextArea {

    private JTextArea text;

    public LineNumberView(JTextArea textArea) {
        this.text = textArea;

        setBackground(new Color(50, 50, 50));
        setForeground(Color.GRAY);
        setEditable(false);
        setFont(textArea.getFont());

        text.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                updateLines();
            }

            public void removeUpdate(DocumentEvent e) {
                updateLines();
            }

            public void changedUpdate(DocumentEvent e) {
                updateLines();
            }
        });

        updateLines();
    }

    private void updateLines() {
        int lines = text.getLineCount();
        StringBuilder sb = new StringBuilder();

        for (int i = 1; i <= lines; i++) {
            sb.append(i).append("\n");
        }

        setText(sb.toString());
    }
}