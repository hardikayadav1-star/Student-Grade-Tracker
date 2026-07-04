import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class StudentGradeTracker extends JFrame {

    // Inner class to store student data
    class Student {
        String name;
        int marks;

        Student(String name, int marks) {
            this.name = name;
            this.marks = marks;
        }
    }

    ArrayList<Student> students = new ArrayList<>();

    JTextField nameField, marksField;
    JTextArea outputArea;

    public StudentGradeTracker() {

        setTitle("Student Grade Tracker");
        setSize(450, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Layout
        setLayout(new BorderLayout());

        // Top Panel
        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Enter Student Details"));

        inputPanel.add(new JLabel("Student Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Marks (0 - 100):"));
        marksField = new JTextField();
        inputPanel.add(marksField);

        JButton addButton = new JButton("Add Student");
        JButton reportButton = new JButton("Show Report");

        inputPanel.add(addButton);
        inputPanel.add(reportButton);

        add(inputPanel, BorderLayout.NORTH);

        // Output Area
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Consolas", Font.PLAIN, 14));
        add(new JScrollPane(outputArea), BorderLayout.CENTER);

        // Button Actions
        addButton.addActionListener(e -> addStudent());
        reportButton.addActionListener(e -> showReport());
    }

    void addStudent() {
        String name = nameField.getText().trim();
        String marksText = marksField.getText().trim();

        if (name.isEmpty() || marksText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required!");
            return;
        }

        int marks;
        try {
            marks = Integer.parseInt(marksText);
            if (marks < 0 || marks > 100)
                throw new NumberFormatException();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Marks must be between 0 and 100");
            return;
        }

        students.add(new Student(name, marks));
        outputArea.append("Added: " + name + " | Marks: " + marks + "\n");

        nameField.setText("");
        marksField.setText("");
    }

    void showReport() {
        if (students.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No student data available!");
            return;
        }

        int total = 0;
        int highest = Integer.MIN_VALUE;
        int lowest = Integer.MAX_VALUE;

        outputArea.setText("----- Student Report -----\n");

        for (Student s : students) {
            outputArea.append(s.name + " : " + s.marks + "\n");
            total += s.marks;
            highest = Math.max(highest, s.marks);
            lowest = Math.min(lowest, s.marks);
        }

        double average = (double) total / students.size();

        outputArea.append("\n--------------------------\n");
        outputArea.append("Average Marks : " + String.format("%.2f", average) + "\n");
        outputArea.append("Highest Marks : " + highest + "\n");
        outputArea.append("Lowest Marks  : " + lowest + "\n");
    }

    public static void main(String[] args) {
        new StudentGradeTracker().setVisible(true);
    }
}