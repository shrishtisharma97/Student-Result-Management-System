
package com.student;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Student Result Management System");
            frame.setSize(1100, 720);
            frame.setMinimumSize(new Dimension(950, 620));
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);
            frame.setLayout(new BorderLayout());

            // HEADER
            JPanel header = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 16));
            header.setBackground(new Color(25, 45, 75));
            header.setPreferredSize(new Dimension(1000, 62));

            JLabel heading = new JLabel("STUDENT RESULT MANAGEMENT SYSTEM");
            heading.setForeground(Color.WHITE);
            heading.setFont(new Font("Arial", Font.BOLD, 21));
            header.add(heading);

            // SIDEBAR
            JPanel sidebar = new JPanel();
            sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
            sidebar.setBackground(new Color(35, 55, 85));
            sidebar.setBorder(BorderFactory.createEmptyBorder(18, 10, 18, 10));
            sidebar.setPreferredSize(new Dimension(195, 0));

            JButton dashboard = new JButton("Dashboard");
            JButton addStudent = new JButton("Add Student");
            JButton viewStudents = new JButton("View Students");
            JButton editStudent = new JButton("Edit Student");
            JButton deleteStudent = new JButton("Delete Student");
            JButton manageMarks = new JButton("Manage Marks");
            JButton viewResults = new JButton("View Results");

            JButton[] navigationButtons = {
                dashboard, addStudent, viewStudents, editStudent,
                deleteStudent, manageMarks, viewResults
            };

            for (JButton button : navigationButtons) {
                button.setFont(new Font("Arial", Font.BOLD, 13));
                button.setForeground(new Color(35, 55, 85));
                button.setBackground(new Color(239, 244, 250));
                button.setFocusPainted(false);
                button.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(190, 205, 222)),
                    BorderFactory.createEmptyBorder(10, 12, 10, 12)
                ));
                button.setAlignmentX(Component.CENTER_ALIGNMENT);
                button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 52));
                button.setPreferredSize(new Dimension(175, 52));
                button.setCursor(new Cursor(Cursor.HAND_CURSOR));
                sidebar.add(button);
                sidebar.add(Box.createVerticalStrut(9));
            }
            sidebar.add(Box.createVerticalGlue());

            // CARD LAYOUT
            CardLayout cardLayout = new CardLayout();
            JPanel content = new JPanel(cardLayout);

            // DASHBOARD
            JPanel dashboardPanel = new JPanel(new BorderLayout(20, 20));
            dashboardPanel.setBackground(new Color(245, 247, 250));
            dashboardPanel.setBorder(
                BorderFactory.createEmptyBorder(30, 30, 30, 30)
            );

            JLabel welcome = new JLabel("Dashboard Overview");
            welcome.setFont(new Font("Arial", Font.BOLD, 26));

            // STATISTIC CARDS
            JPanel cardsPanel = new JPanel(new GridLayout(1, 3, 18, 0));
            cardsPanel.setBackground(new Color(245, 247, 250));
            cardsPanel.setPreferredSize(new Dimension(800, 175));
            cardsPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 175));

            JPanel totalCard = new JPanel(new BorderLayout(5, 12));
            totalCard.setBackground(new Color(225, 238, 255));
            totalCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(205, 222, 245)),
                BorderFactory.createEmptyBorder(18, 12, 18, 12)
            ));

            JLabel totalNumber = new JLabel("0", JLabel.CENTER);
            totalNumber.setFont(new Font("Arial", Font.BOLD, 34));
            totalNumber.setForeground(new Color(38, 83, 145));

            JLabel totalText = new JLabel("TOTAL STUDENTS", JLabel.CENTER);
            totalText.setFont(new Font("Arial", Font.BOLD, 13));
            totalText.setForeground(new Color(65, 78, 96));

            totalCard.add(totalNumber, BorderLayout.CENTER);
            totalCard.add(totalText, BorderLayout.SOUTH);

            JPanel passedCard = new JPanel(new BorderLayout(5, 12));
            passedCard.setBackground(new Color(225, 245, 230));
            passedCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(198, 230, 207)),
                BorderFactory.createEmptyBorder(18, 12, 18, 12)
            ));

            JLabel passedNumber = new JLabel("0", JLabel.CENTER);
            passedNumber.setFont(new Font("Arial", Font.BOLD, 34));
            passedNumber.setForeground(new Color(37, 125, 69));

            JLabel passedText = new JLabel("PASSED", JLabel.CENTER);
            passedText.setFont(new Font("Arial", Font.BOLD, 13));
            passedText.setForeground(new Color(65, 78, 96));

            passedCard.add(passedNumber, BorderLayout.CENTER);
            passedCard.add(passedText, BorderLayout.SOUTH);

            JPanel failedCard = new JPanel(new BorderLayout(5, 12));
            failedCard.setBackground(new Color(255, 230, 230));
            failedCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(245, 205, 205)),
                BorderFactory.createEmptyBorder(18, 12, 18, 12)
            ));

            JLabel failedNumber = new JLabel("0", JLabel.CENTER);
            failedNumber.setFont(new Font("Arial", Font.BOLD, 34));
            failedNumber.setForeground(new Color(175, 65, 65));

            JLabel failedText = new JLabel("FAILED", JLabel.CENTER);
            failedText.setFont(new Font("Arial", Font.BOLD, 13));
            failedText.setForeground(new Color(65, 78, 96));

            failedCard.add(failedNumber, BorderLayout.CENTER);
            failedCard.add(failedText, BorderLayout.SOUTH);

            cardsPanel.add(totalCard);
            cardsPanel.add(passedCard);
            cardsPanel.add(failedCard);

            // QUICK OVERVIEW
            JPanel summaryPanel = new JPanel();
            summaryPanel.setLayout(new BoxLayout(summaryPanel, BoxLayout.Y_AXIS));
            summaryPanel.setBackground(Color.WHITE);
            summaryPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(225, 230, 237)),
                BorderFactory.createEmptyBorder(18, 20, 18, 20)
            ));
            summaryPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
            summaryPanel.setPreferredSize(new Dimension(650, 125));
            summaryPanel.setMaximumSize(new Dimension(650, 125));

            JLabel summaryHeading = new JLabel("Quick Overview");
            summaryHeading.setFont(new Font("Arial", Font.BOLD, 17));
            summaryHeading.setForeground(new Color(40, 55, 75));

            JLabel passRateLabel = new JLabel("Pass Percentage: 0.00%");
            passRateLabel.setFont(new Font("Arial", Font.PLAIN, 13));
            passRateLabel.setForeground(new Color(75, 85, 100));

            JProgressBar passRateBar = new JProgressBar(0, 100);
            passRateBar.setValue(0);
            passRateBar.setStringPainted(false);
            passRateBar.setForeground(new Color(48, 155, 92));
            passRateBar.setBackground(new Color(232, 237, 242));
            passRateBar.setPreferredSize(new Dimension(500, 12));
            passRateBar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 12));

            summaryPanel.add(summaryHeading);
            summaryPanel.add(Box.createVerticalStrut(12));
            summaryPanel.add(passRateLabel);
            summaryPanel.add(Box.createVerticalStrut(8));
            summaryPanel.add(passRateBar);

            // LOAD DASHBOARD STATISTICS
            Runnable loadDashboardStats = () -> {

                String sql = "SELECT "
                    + "(SELECT COUNT(*) FROM students) AS total_students, "
                    + "(SELECT COUNT(*) FROM ( "
                    + "SELECT student_id FROM marks GROUP BY student_id "
                    + "HAVING SUM(CASE WHEN obtained_marks * 100 < total_marks * 33 "
                    + "THEN 1 ELSE 0 END) = 0 "
                    + ") AS passed_list) AS passed_students, "
                    + "(SELECT COUNT(*) FROM ( "
                    + "SELECT student_id FROM marks GROUP BY student_id "
                    + "HAVING SUM(CASE WHEN obtained_marks * 100 < total_marks * 33 "
                    + "THEN 1 ELSE 0 END) > 0 "
                    + ") AS failed_list) AS failed_students";

                try (
                    Connection con = DatabaseConnection.getConnection();
                    PreparedStatement ps = con.prepareStatement(sql);
                    ResultSet rs = ps.executeQuery()
                ) {
                    if (rs.next()) {
                        int total = rs.getInt("total_students");
                        int passed = rs.getInt("passed_students");
                        int failed = rs.getInt("failed_students");

                        totalNumber.setText(String.valueOf(total));
                        passedNumber.setText(String.valueOf(passed));
                        failedNumber.setText(String.valueOf(failed));

                        int studentsWithResults = passed + failed;
                        double passRate = studentsWithResults == 0
                            ? 0.0 : (passed * 100.0) / studentsWithResults;

                        passRateLabel.setText(
                            "Pass Percentage: " + String.format("%.2f%%", passRate)
                            + "  (students with marks)"
                        );
                        passRateBar.setValue((int) Math.round(passRate));
                    }
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(
                        frame, "Dashboard Database Error: " + ex.getMessage()
                    );
                }
            };

            JPanel dashboardBody = new JPanel();
            dashboardBody.setLayout(new BoxLayout(dashboardBody, BoxLayout.Y_AXIS));
            dashboardBody.setBackground(new Color(245, 247, 250));
            dashboardBody.add(cardsPanel);
            dashboardBody.add(Box.createVerticalStrut(24));

            JPanel overviewWrapper = new JPanel(new GridBagLayout());
            overviewWrapper.setBackground(new Color(245, 247, 250));
            overviewWrapper.setAlignmentX(Component.CENTER_ALIGNMENT);
            overviewWrapper.setMaximumSize(new Dimension(Integer.MAX_VALUE, 150));
            overviewWrapper.add(summaryPanel, new GridBagConstraints());

            dashboardBody.add(overviewWrapper);

            dashboardPanel.add(welcome, BorderLayout.NORTH);
            dashboardPanel.add(dashboardBody, BorderLayout.CENTER);

            // ADD STUDENT SCREEN
            JPanel addStudentPanel = new JPanel(new BorderLayout(20, 30));
            addStudentPanel.setBackground(new Color(245, 247, 250));
            addStudentPanel.setBorder(
                BorderFactory.createEmptyBorder(30, 40, 30, 40)
            );

            JLabel formHeading = new JLabel("Add New Student");
            formHeading.setFont(new Font("Arial", Font.BOLD, 26));
            addStudentPanel.add(formHeading, BorderLayout.NORTH);

            JPanel formPanel = new JPanel(new GridLayout(4, 2, 15, 15));
            formPanel.setBackground(new Color(245, 247, 250));
            formPanel.setPreferredSize(new Dimension(750, 220));

            JTextField nameField = new JTextField(20);
            JTextField rollField = new JTextField(20);
            JTextField emailField = new JTextField(20);

            String[] courses = {
                "Select Course", "BCA", "MCA", "BBA", "MBA", "B.Tech"
            };

            JComboBox<String> courseBox = new JComboBox<>(courses);

            formPanel.add(new JLabel("Student Name"));
            formPanel.add(nameField);
            formPanel.add(new JLabel("Roll Number"));
            formPanel.add(rollField);
            formPanel.add(new JLabel("Email"));
            formPanel.add(emailField);
            formPanel.add(new JLabel("Course"));
            formPanel.add(courseBox);

            JPanel formContainer = new JPanel(new GridBagLayout());
            formContainer.setBackground(new Color(245, 247, 250));
            formContainer.add(formPanel);

            addStudentPanel.add(formContainer, BorderLayout.CENTER);

            JButton saveButton = new JButton("Save Student");

            JPanel buttonPanel = new JPanel();
            buttonPanel.setBackground(new Color(245, 247, 250));
            buttonPanel.add(saveButton);

            addStudentPanel.add(buttonPanel, BorderLayout.SOUTH);

            // SAVE STUDENT
            saveButton.addActionListener(e -> {

                String name = nameField.getText().trim();
                String roll = rollField.getText().trim();
                String email = emailField.getText().trim();
                String course = (String) courseBox.getSelectedItem();

                if (name.isEmpty() || roll.isEmpty()
                    || email.isEmpty() || courseBox.getSelectedIndex() == 0) {

                    JOptionPane.showMessageDialog(frame, "Please fill all fields!");

                } else if (!roll.matches("\\d+")) {

                    JOptionPane.showMessageDialog(
                        frame, "Roll Number must contain digits only!"
                    );

                } else if (!email.matches(
                    "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
                )) {

                    JOptionPane.showMessageDialog(
                        frame, "Please enter a valid email!"
                    );

                } else {

                    String sql = "INSERT INTO students "
                        + "(name, roll_number, email, course) VALUES (?, ?, ?, ?)";

                    try (
                        Connection con = DatabaseConnection.getConnection();
                        PreparedStatement ps = con.prepareStatement(sql)
                    ) {
                        ps.setString(1, name);
                        ps.setString(2, roll);
                        ps.setString(3, email);
                        ps.setString(4, course);

                        int rows = ps.executeUpdate();

                        if (rows > 0) {
                            JOptionPane.showMessageDialog(
                                frame, "Student Saved Successfully!"
                            );

                            nameField.setText("");
                            rollField.setText("");
                            emailField.setText("");
                            courseBox.setSelectedIndex(0);
                        }

                    } catch (SQLException ex) {
                        if ("23000".equals(ex.getSQLState())) {
                            JOptionPane.showMessageDialog(
                                frame, "This Roll Number already exists!"
                            );
                        } else {
                            JOptionPane.showMessageDialog(
                                frame, "Database Error: " + ex.getMessage()
                            );
                        }
                    }
                }
            });

            // VIEW STUDENTS SCREEN
            JPanel viewStudentPanel = new JPanel(new BorderLayout(15, 15));
            viewStudentPanel.setBackground(new Color(245, 247, 250));
            viewStudentPanel.setBorder(
                BorderFactory.createEmptyBorder(25, 25, 25, 25)
            );

            JLabel viewHeading = new JLabel("All Students");
            viewHeading.setFont(new Font("Arial", Font.BOLD, 26));

            String[] columns = {
                "ID", "Name", "Roll Number", "Email", "Course", "Created At"
            };

            DefaultTableModel model = new DefaultTableModel(columns, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

            JTable studentTable = new JTable(model);
            studentTable.setRowHeight(28);

            JScrollPane scrollPane = new JScrollPane(studentTable);
            JButton refreshButton = new JButton("Refresh Students");

            JPanel topPanel = new JPanel(new BorderLayout());
            topPanel.setBackground(new Color(245, 247, 250));
            topPanel.add(viewHeading, BorderLayout.WEST);
            topPanel.add(refreshButton, BorderLayout.EAST);

            viewStudentPanel.add(topPanel, BorderLayout.NORTH);
            viewStudentPanel.add(scrollPane, BorderLayout.CENTER);

            // LOAD STUDENTS
            Runnable loadStudents = () -> {

                model.setRowCount(0);

                String sql = "SELECT id, name, roll_number, email, course, created_at "
                    + "FROM students";

                try (
                    Connection con = DatabaseConnection.getConnection();
                    PreparedStatement ps = con.prepareStatement(sql);
                    ResultSet rs = ps.executeQuery()
                ) {
                    while (rs.next()) {
                        Object[] row = {
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("roll_number"),
                            rs.getString("email"),
                            rs.getString("course"),
                            rs.getTimestamp("created_at")
                        };
                        model.addRow(row);
                    }
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(
                        frame, "Database Error: " + ex.getMessage()
                    );
                }
            };

            // EDIT STUDENT SCREEN
            JPanel editPanel = new JPanel(new BorderLayout(20, 25));
            editPanel.setBackground(new Color(245, 247, 250));
            editPanel.setBorder(
                BorderFactory.createEmptyBorder(30, 40, 30, 40)
            );

            JLabel editHeading = new JLabel("Edit Student Details");
            editHeading.setFont(new Font("Arial", Font.BOLD, 26));

            JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
            searchPanel.setBackground(new Color(245, 247, 250));

            JTextField searchRollField = new JTextField(15);
            JButton searchButton = new JButton("Search Student");

            searchPanel.add(new JLabel("Enter Roll Number:"));
            searchPanel.add(searchRollField);
            searchPanel.add(searchButton);

            JPanel editForm = new JPanel(new GridLayout(3, 2, 15, 20));
            editForm.setBackground(new Color(245, 247, 250));
            editForm.setPreferredSize(new Dimension(650, 180));

            JTextField editNameField = new JTextField();
            JTextField editEmailField = new JTextField();
            JComboBox<String> editCourseBox = new JComboBox<>(courses);

            editForm.add(new JLabel("Student Name"));
            editForm.add(editNameField);
            editForm.add(new JLabel("Email"));
            editForm.add(editEmailField);
            editForm.add(new JLabel("Course"));
            editForm.add(editCourseBox);

            JButton updateButton = new JButton("Update Student");
            updateButton.setEnabled(false);

            JPanel editCenter = new JPanel(new GridBagLayout());
            editCenter.setBackground(new Color(245, 247, 250));
            editCenter.add(editForm);

            JPanel editBottom = new JPanel();
            editBottom.setBackground(new Color(245, 247, 250));
            editBottom.add(updateButton);

            JPanel editTop = new JPanel(new BorderLayout());
            editTop.setBackground(new Color(245, 247, 250));
            editTop.add(editHeading, BorderLayout.NORTH);
            editTop.add(searchPanel, BorderLayout.CENTER);

            editPanel.add(editTop, BorderLayout.NORTH);
            editPanel.add(editCenter, BorderLayout.CENTER);
            editPanel.add(editBottom, BorderLayout.SOUTH);

            final String[] selectedRoll = {null};

            // SEARCH STUDENT FOR EDIT
            searchButton.addActionListener(e -> {

                String roll = searchRollField.getText().trim();

                if (roll.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please enter Roll Number!");
                    return;
                }

                String sql = "SELECT name, email, course FROM students WHERE roll_number = ?";

                try (
                    Connection con = DatabaseConnection.getConnection();
                    PreparedStatement ps = con.prepareStatement(sql)
                ) {
                    ps.setString(1, roll);

                    try (ResultSet rs = ps.executeQuery()) {
                        if (rs.next()) {
                            editNameField.setText(rs.getString("name"));
                            editEmailField.setText(rs.getString("email"));
                            editCourseBox.setSelectedItem(rs.getString("course"));

                            selectedRoll[0] = roll;
                            updateButton.setEnabled(true);

                            JOptionPane.showMessageDialog(
                                frame, "Student Found Successfully!"
                            );
                        } else {
                            selectedRoll[0] = null;
                            updateButton.setEnabled(false);
                            editNameField.setText("");
                            editEmailField.setText("");
                            editCourseBox.setSelectedIndex(0);

                            JOptionPane.showMessageDialog(frame, "Student Not Found!");
                        }
                    }
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(
                        frame, "Database Error: " + ex.getMessage()
                    );
                }
            });

            // UPDATE STUDENT
            updateButton.addActionListener(e -> {

                if (selectedRoll[0] == null) {
                    JOptionPane.showMessageDialog(
                        frame, "Please search a student first!"
                    );
                    return;
                }

                String name = editNameField.getText().trim();
                String email = editEmailField.getText().trim();
                String course = (String) editCourseBox.getSelectedItem();

                if (name.isEmpty() || email.isEmpty()
                    || editCourseBox.getSelectedIndex() == 0) {
                    JOptionPane.showMessageDialog(frame, "Please fill all fields!");
                    return;
                }

                if (!email.matches(
                    "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
                )) {
                    JOptionPane.showMessageDialog(frame, "Please enter a valid email!");
                    return;
                }

                String sql = "UPDATE students SET name = ?, email = ?, course = ? "
                    + "WHERE roll_number = ?";

                try (
                    Connection con = DatabaseConnection.getConnection();
                    PreparedStatement ps = con.prepareStatement(sql)
                ) {
                    ps.setString(1, name);
                    ps.setString(2, email);
                    ps.setString(3, course);
                    ps.setString(4, selectedRoll[0]);

                    int rows = ps.executeUpdate();

                    if (rows > 0) {
                        JOptionPane.showMessageDialog(
                            frame, "Student Updated Successfully!"
                        );

                        editNameField.setText("");
                        editEmailField.setText("");
                        editCourseBox.setSelectedIndex(0);
                        searchRollField.setText("");
                        selectedRoll[0] = null;
                        updateButton.setEnabled(false);
                    } else {
                        JOptionPane.showMessageDialog(frame, "Student Update Failed!");
                    }

                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(
                        frame, "Database Error: " + ex.getMessage()
                    );
                }
            });

            // DELETE STUDENT SCREEN
            JPanel deletePanel = new JPanel(new BorderLayout(20, 25));
            deletePanel.setBackground(new Color(245, 247, 250));
            deletePanel.setBorder(
                BorderFactory.createEmptyBorder(30, 40, 30, 40)
            );

            JLabel deleteHeading = new JLabel("Delete Student");
            deleteHeading.setFont(new Font("Arial", Font.BOLD, 26));

            JPanel deleteSearchPanel = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 10, 15)
            );
            deleteSearchPanel.setBackground(new Color(245, 247, 250));

            JTextField deleteRollField = new JTextField(15);
            JButton deleteSearchButton = new JButton("Search Student");

            deleteSearchPanel.add(new JLabel("Enter Roll Number:"));
            deleteSearchPanel.add(deleteRollField);
            deleteSearchPanel.add(deleteSearchButton);

            JPanel detailsPanel = new JPanel(new GridLayout(4, 2, 15, 20));
            detailsPanel.setBackground(new Color(245, 247, 250));
            detailsPanel.setPreferredSize(new Dimension(650, 220));

            JLabel deleteNameValue = new JLabel("-");
            JLabel deleteRollValue = new JLabel("-");
            JLabel deleteEmailValue = new JLabel("-");
            JLabel deleteCourseValue = new JLabel("-");

            detailsPanel.add(new JLabel("Student Name:"));
            detailsPanel.add(deleteNameValue);
            detailsPanel.add(new JLabel("Roll Number:"));
            detailsPanel.add(deleteRollValue);
            detailsPanel.add(new JLabel("Email:"));
            detailsPanel.add(deleteEmailValue);
            detailsPanel.add(new JLabel("Course:"));
            detailsPanel.add(deleteCourseValue);

            JButton deleteButton = new JButton("Delete Student");
            deleteButton.setEnabled(false);

            JPanel detailsContainer = new JPanel(new GridBagLayout());
            detailsContainer.setBackground(new Color(245, 247, 250));
            detailsContainer.add(detailsPanel);

            JPanel deleteTop = new JPanel(new BorderLayout());
            deleteTop.setBackground(new Color(245, 247, 250));
            deleteTop.add(deleteHeading, BorderLayout.NORTH);
            deleteTop.add(deleteSearchPanel, BorderLayout.CENTER);

            JPanel deleteBottom = new JPanel();
            deleteBottom.setBackground(new Color(245, 247, 250));
            deleteBottom.add(deleteButton);

            deletePanel.add(deleteTop, BorderLayout.NORTH);
            deletePanel.add(detailsContainer, BorderLayout.CENTER);
            deletePanel.add(deleteBottom, BorderLayout.SOUTH);

            final String[] deleteSelectedRoll = {null};

            // SEARCH STUDENT FOR DELETE
            deleteSearchButton.addActionListener(e -> {

                String roll = deleteRollField.getText().trim();

                // Clear any previously selected student
                deleteSelectedRoll[0] = null;
                deleteButton.setEnabled(false);
                deleteNameValue.setText("-");
                deleteRollValue.setText("-");
                deleteEmailValue.setText("-");
                deleteCourseValue.setText("-");

                if (roll.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please enter Roll Number!");
                    return;
                }

                String sql = "SELECT name, roll_number, email, course "
                    + "FROM students WHERE roll_number = ?";

                try (
                    Connection con = DatabaseConnection.getConnection();
                    PreparedStatement ps = con.prepareStatement(sql)
                ) {
                    ps.setString(1, roll);

                    try (ResultSet rs = ps.executeQuery()) {
                        if (rs.next()) {
                            deleteNameValue.setText(rs.getString("name"));
                            deleteRollValue.setText(rs.getString("roll_number"));
                            deleteEmailValue.setText(rs.getString("email"));
                            deleteCourseValue.setText(rs.getString("course"));

                            deleteSelectedRoll[0] = roll;
                            deleteButton.setEnabled(true);

                            JOptionPane.showMessageDialog(
                                frame, "Student Found Successfully!"
                            );
                        } else {
                            JOptionPane.showMessageDialog(frame, "Student Not Found!");
                        }
                    }

                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(
                        frame, "Database Error: " + ex.getMessage()
                    );
                }
            });

            // DELETE STUDENT AND ITS MARKS - TRANSACTION
            deleteButton.addActionListener(e -> {

                if (deleteSelectedRoll[0] == null) {
                    JOptionPane.showMessageDialog(
                        frame, "Please search a student first!"
                    );
                    return;
                }

                int choice = JOptionPane.showConfirmDialog(
                    frame,
                    "Are you sure you want to delete this student?\n"
                        + "All marks belonging to this student will also be deleted.",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE
                );

                if (choice != JOptionPane.YES_OPTION) {
                    return;
                }

                Connection con = null;

                try {
                    con = DatabaseConnection.getConnection();
                    con.setAutoCommit(false);

                    int studentId = -1;

                    // Find and lock the student record
                    String findSql = "SELECT id FROM students "
                        + "WHERE roll_number = ? FOR UPDATE";

                    try (PreparedStatement findPs = con.prepareStatement(findSql)) {
                        findPs.setString(1, deleteSelectedRoll[0]);

                        try (ResultSet rs = findPs.executeQuery()) {
                            if (rs.next()) {
                                studentId = rs.getInt("id");
                            }
                        }
                    }

                    if (studentId == -1) {
                        con.rollback();
                        JOptionPane.showMessageDialog(
                            frame, "Student no longer exists!"
                        );
                        return;
                    }

                    // Delete all marks of this student first
                    String deleteMarksSql = "DELETE FROM marks WHERE student_id = ?";

                    try (PreparedStatement marksPs =
                        con.prepareStatement(deleteMarksSql)) {

                        marksPs.setInt(1, studentId);
                        marksPs.executeUpdate();
                    }

                    // Now delete the student
                    String deleteStudentSql = "DELETE FROM students WHERE id = ?";

                    int rows;

                    try (PreparedStatement studentPs =
                        con.prepareStatement(deleteStudentSql)) {

                        studentPs.setInt(1, studentId);
                        rows = studentPs.executeUpdate();
                    }

                    if (rows > 0) {
                        con.commit();

                        JOptionPane.showMessageDialog(
                            frame, "Student and associated marks deleted successfully!"
                        );

                        deleteRollField.setText("");
                        deleteNameValue.setText("-");
                        deleteRollValue.setText("-");
                        deleteEmailValue.setText("-");
                        deleteCourseValue.setText("-");

                        deleteSelectedRoll[0] = null;
                        deleteButton.setEnabled(false);

                        // Refresh student list and dashboard
                        loadStudents.run();
                        loadDashboardStats.run();

                    } else {
                        con.rollback();
                        JOptionPane.showMessageDialog(
                            frame, "Student Delete Failed!"
                        );
                    }

                } catch (SQLException ex) {

                    if (con != null) {
                        try {
                            con.rollback();
                        } catch (SQLException rollbackEx) {
                            ex.addSuppressed(rollbackEx);
                        }
                    }

                    JOptionPane.showMessageDialog(
                        frame, "Database Error: " + ex.getMessage()
                    );

                } finally {
                    if (con != null) {
                        try {
                            con.setAutoCommit(true);
                            con.close();
                        } catch (SQLException ex) {
                            ex.printStackTrace();
                        }
                    }
                }
            });

            // MANAGE MARKS SCREEN
            JPanel manageMarksPanel = new JPanel(new BorderLayout(15, 15));
            manageMarksPanel.setBackground(new Color(245, 247, 250));
            manageMarksPanel.setBorder(
                BorderFactory.createEmptyBorder(25, 25, 25, 25)
            );

            JLabel marksHeading = new JLabel("Manage Student Marks");
            marksHeading.setFont(new Font("Arial", Font.BOLD, 26));

            JTextField marksRollField = new JTextField(15);
            JButton marksSearchButton = new JButton("Search Student");

            JPanel marksSearchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
            marksSearchPanel.setBackground(new Color(245, 247, 250));
            marksSearchPanel.add(new JLabel("Enter Roll Number:"));
            marksSearchPanel.add(marksRollField);
            marksSearchPanel.add(marksSearchButton);

            JLabel marksStudentName = new JLabel("Student: -");
            JLabel marksStudentCourse = new JLabel("Course: -");

            JPanel marksStudentInfo = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 25, 8)
            );
            marksStudentInfo.setBackground(new Color(245, 247, 250));
            marksStudentInfo.add(marksStudentName);
            marksStudentInfo.add(marksStudentCourse);

            JPanel marksTopPanel = new JPanel(new BorderLayout(5, 5));
            marksTopPanel.setBackground(new Color(245, 247, 250));
            marksTopPanel.add(marksHeading, BorderLayout.NORTH);

            JPanel marksTopDetails = new JPanel(new BorderLayout());
            marksTopDetails.setBackground(new Color(245, 247, 250));
            marksTopDetails.add(marksSearchPanel, BorderLayout.NORTH);
            marksTopDetails.add(marksStudentInfo, BorderLayout.SOUTH);
            marksTopPanel.add(marksTopDetails, BorderLayout.CENTER);

            String[] marksColumns = {
                "Subject", "Total Marks", "Obtained Marks"
            };

            DefaultTableModel marksModel = new DefaultTableModel(marksColumns, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

            JTable marksTable = new JTable(marksModel);
            marksTable.setRowHeight(28);
            JScrollPane marksScrollPane = new JScrollPane(marksTable);

            JTextField subjectField = new JTextField();
            JTextField totalMarksField = new JTextField();
            JTextField obtainedMarksField = new JTextField();

            JButton saveMarksButton = new JButton("Save Marks");
            JButton updateMarksButton = new JButton("Update Selected");
            JButton deleteMarksButton = new JButton("Delete Selected");

            saveMarksButton.setEnabled(false);
            updateMarksButton.setEnabled(false);
            deleteMarksButton.setEnabled(false);

            JPanel marksForm = new JPanel(new GridLayout(2, 4, 10, 8));
            marksForm.setBackground(new Color(245, 247, 250));
            marksForm.add(new JLabel("Subject"));
            marksForm.add(new JLabel("Total Marks"));
            marksForm.add(new JLabel("Obtained Marks"));
            marksForm.add(new JLabel(""));
            marksForm.add(subjectField);
            marksForm.add(totalMarksField);
            marksForm.add(obtainedMarksField);
            marksForm.add(saveMarksButton);

            JPanel marksActionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
            marksActionPanel.setBackground(new Color(245, 247, 250));
            marksActionPanel.add(updateMarksButton);
            marksActionPanel.add(deleteMarksButton);

            JPanel marksBottomPanel = new JPanel(new BorderLayout());
            marksBottomPanel.setBackground(new Color(245, 247, 250));
            marksBottomPanel.add(marksForm, BorderLayout.CENTER);
            marksBottomPanel.add(marksActionPanel, BorderLayout.SOUTH);

            manageMarksPanel.add(marksTopPanel, BorderLayout.NORTH);
            manageMarksPanel.add(marksScrollPane, BorderLayout.CENTER);
            manageMarksPanel.add(marksBottomPanel, BorderLayout.SOUTH);

            final int[] selectedStudentId = {-1};
            final String[] selectedSubject = {null};

            // SELECT A MARKS ROW
            marksTable.getSelectionModel().addListSelectionListener(e -> {
                if (!e.getValueIsAdjusting()) {
                    int row = marksTable.getSelectedRow();

                    if (row >= 0) {
                        selectedSubject[0] = marksModel.getValueAt(row, 0).toString();
                        subjectField.setText(selectedSubject[0]);
                        totalMarksField.setText(
                            marksModel.getValueAt(row, 1).toString()
                        );
                        obtainedMarksField.setText(
                            marksModel.getValueAt(row, 2).toString()
                        );
                        updateMarksButton.setEnabled(true);
                        deleteMarksButton.setEnabled(true);
                    } else {
                        selectedSubject[0] = null;
                        updateMarksButton.setEnabled(false);
                        deleteMarksButton.setEnabled(false);
                    }
                }
            });

            // LOAD MARKS
            Runnable loadStudentMarks = () -> {

                marksModel.setRowCount(0);
                selectedSubject[0] = null;
                updateMarksButton.setEnabled(false);
                deleteMarksButton.setEnabled(false);
                subjectField.setText("");
                totalMarksField.setText("");
                obtainedMarksField.setText("");

                if (selectedStudentId[0] == -1) {
                    return;
                }

                String sql = "SELECT subject, total_marks, obtained_marks "
                    + "FROM marks WHERE student_id = ? ORDER BY subject";

                try (
                    Connection con = DatabaseConnection.getConnection();
                    PreparedStatement ps = con.prepareStatement(sql)
                ) {
                    ps.setInt(1, selectedStudentId[0]);

                    try (ResultSet rs = ps.executeQuery()) {
                        while (rs.next()) {
                            Object[] row = {
                                rs.getString("subject"),
                                rs.getInt("total_marks"),
                                rs.getInt("obtained_marks")
                            };
                            marksModel.addRow(row);
                        }
                    }
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(
                        frame, "Database Error: " + ex.getMessage()
                    );
                }
            };

            // SEARCH STUDENT BEFORE ADDING MARKS
            marksSearchButton.addActionListener(e -> {

                String roll = marksRollField.getText().trim();

                selectedStudentId[0] = -1;
                selectedSubject[0] = null;
                saveMarksButton.setEnabled(false);
                updateMarksButton.setEnabled(false);
                deleteMarksButton.setEnabled(false);
                marksModel.setRowCount(0);
                marksStudentName.setText("Student: -");
                marksStudentCourse.setText("Course: -");

                if (roll.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please enter Roll Number!");
                    return;
                }

                String sql = "SELECT id, name, course FROM students WHERE roll_number = ?";

                try (
                    Connection con = DatabaseConnection.getConnection();
                    PreparedStatement ps = con.prepareStatement(sql)
                ) {
                    ps.setString(1, roll);

                    try (ResultSet rs = ps.executeQuery()) {
                        if (rs.next()) {
                            selectedStudentId[0] = rs.getInt("id");
                            marksStudentName.setText(
                                "Student: " + rs.getString("name")
                            );
                            marksStudentCourse.setText(
                                "Course: " + rs.getString("course")
                            );

                            saveMarksButton.setEnabled(true);
                            loadStudentMarks.run();

                            JOptionPane.showMessageDialog(
                                frame, "Student Found Successfully!"
                            );
                        } else {
                            JOptionPane.showMessageDialog(frame, "Student Not Found!");
                        }
                    }
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(
                        frame, "Database Error: " + ex.getMessage()
                    );
                }
            });

            // SAVE MARKS
            saveMarksButton.addActionListener(e -> {

                if (selectedStudentId[0] == -1) {
                    JOptionPane.showMessageDialog(
                        frame, "Please search a student first!"
                    );
                    return;
                }

                String subject = subjectField.getText().trim();
                String totalMarksInput = totalMarksField.getText().trim();
                String obtainedText = obtainedMarksField.getText().trim();

                if (subject.isEmpty() || totalMarksInput.isEmpty()
                    || obtainedText.isEmpty()) {
                    JOptionPane.showMessageDialog(
                        frame, "Please fill all marks fields!"
                    );
                    return;
                }

                if (!totalMarksInput.matches("\\d+")
                    || !obtainedText.matches("\\d+")) {
                    JOptionPane.showMessageDialog(
                        frame, "Marks must contain numbers only!"
                    );
                    return;
                }

                int totalMarks = Integer.parseInt(totalMarksInput);
                int obtainedMarks = Integer.parseInt(obtainedText);

                if (totalMarks <= 0) {
                    JOptionPane.showMessageDialog(
                        frame, "Total Marks must be greater than 0!"
                    );
                    return;
                }

                if (obtainedMarks < 0 || obtainedMarks > totalMarks) {
                    JOptionPane.showMessageDialog(
                        frame, "Obtained Marks must be between 0 and Total Marks!"
                    );
                    return;
                }

                String sql = "INSERT INTO marks "
                    + "(student_id, subject, total_marks, obtained_marks) "
                    + "VALUES (?, ?, ?, ?)";

                try (
                    Connection con = DatabaseConnection.getConnection();
                    PreparedStatement ps = con.prepareStatement(sql)
                ) {
                    ps.setInt(1, selectedStudentId[0]);
                    ps.setString(2, subject);
                    ps.setInt(3, totalMarks);
                    ps.setInt(4, obtainedMarks);

                    int rows = ps.executeUpdate();

                    if (rows > 0) {
                        JOptionPane.showMessageDialog(
                            frame, "Marks Saved Successfully!"
                        );

                        subjectField.setText("");
                        totalMarksField.setText("");
                        obtainedMarksField.setText("");
                        marksTable.clearSelection();
                        loadStudentMarks.run();
                    }

                } catch (SQLException ex) {
                    if ("23000".equals(ex.getSQLState())) {
                        JOptionPane.showMessageDialog(
                            frame, "Marks for this subject already exist for this student!"
                        );
                    } else {
                        JOptionPane.showMessageDialog(
                            frame, "Database Error: " + ex.getMessage()
                        );
                    }
                }
            });

            // UPDATE SELECTED SUBJECT MARKS
            updateMarksButton.addActionListener(e -> {

                if (selectedStudentId[0] == -1 || selectedSubject[0] == null) {
                    JOptionPane.showMessageDialog(
                        frame, "Please select a marks row first!"
                    );
                    return;
                }

                String newSubject = subjectField.getText().trim();
                String updatedTotalText = totalMarksField.getText().trim();
                String obtainedText = obtainedMarksField.getText().trim();

                if (newSubject.isEmpty() || updatedTotalText.isEmpty()
                    || obtainedText.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please fill all marks fields!");
                    return;
                }

                if (!updatedTotalText.matches("\\d+") || !obtainedText.matches("\\d+")) {
                    JOptionPane.showMessageDialog(
                        frame, "Marks must contain numbers only!"
                    );
                    return;
                }

                int total = Integer.parseInt(updatedTotalText);
                int obtained = Integer.parseInt(obtainedText);

                if (total <= 0 || obtained < 0 || obtained > total) {
                    JOptionPane.showMessageDialog(
                        frame, "Enter valid marks. Obtained marks cannot exceed total marks."
                    );
                    return;
                }

                String sql = "UPDATE marks SET subject = ?, total_marks = ?, "
                    + "obtained_marks = ? WHERE student_id = ? AND subject = ?";

                try (
                    Connection con = DatabaseConnection.getConnection();
                    PreparedStatement ps = con.prepareStatement(sql)
                ) {
                    ps.setString(1, newSubject);
                    ps.setInt(2, total);
                    ps.setInt(3, obtained);
                    ps.setInt(4, selectedStudentId[0]);
                    ps.setString(5, selectedSubject[0]);

                    int rows = ps.executeUpdate();

                    if (rows > 0) {
                        JOptionPane.showMessageDialog(
                            frame, "Marks Updated Successfully!"
                        );
                        loadStudentMarks.run();
                    } else {
                        JOptionPane.showMessageDialog(frame, "Marks Update Failed!");
                    }

                } catch (SQLException ex) {
                    if ("23000".equals(ex.getSQLState())) {
                        JOptionPane.showMessageDialog(
                            frame, "This subject already exists for this student!"
                        );
                    } else {
                        JOptionPane.showMessageDialog(
                            frame, "Database Error: " + ex.getMessage()
                        );
                    }
                }
            });

            // DELETE SELECTED SUBJECT MARKS
            deleteMarksButton.addActionListener(e -> {

                if (selectedStudentId[0] == -1 || selectedSubject[0] == null) {
                    JOptionPane.showMessageDialog(
                        frame, "Please select a marks row first!"
                    );
                    return;
                }

                int choice = JOptionPane.showConfirmDialog(
                    frame,
                    "Are you sure you want to delete marks for " + selectedSubject[0] + "?",
                    "Confirm Delete Marks",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE
                );

                if (choice == JOptionPane.YES_OPTION) {

                    String sql = "DELETE FROM marks WHERE student_id = ? AND subject = ?";

                    try (
                        Connection con = DatabaseConnection.getConnection();
                        PreparedStatement ps = con.prepareStatement(sql)
                    ) {
                        ps.setInt(1, selectedStudentId[0]);
                        ps.setString(2, selectedSubject[0]);

                        int rows = ps.executeUpdate();

                        if (rows > 0) {
                            JOptionPane.showMessageDialog(
                                frame, "Marks Deleted Successfully!"
                            );
                            loadStudentMarks.run();
                        } else {
                            JOptionPane.showMessageDialog(frame, "Marks Delete Failed!");
                        }

                    } catch (SQLException ex) {
                        JOptionPane.showMessageDialog(
                            frame, "Database Error: " + ex.getMessage()
                        );
                    }
                }
            });

            // VIEW RESULTS SCREEN
            JPanel resultsPanel = new JPanel(new BorderLayout(15, 15));
            resultsPanel.setBackground(new Color(245, 247, 250));
            resultsPanel.setBorder(
                BorderFactory.createEmptyBorder(25, 25, 25, 25)
            );

            JLabel resultsHeading = new JLabel("View Student Results");
            resultsHeading.setFont(new Font("Arial", Font.BOLD, 26));

            JTextField resultRollField = new JTextField(15);
            JButton resultSearchButton = new JButton("Search Result");

            JPanel resultSearchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
            resultSearchPanel.setBackground(new Color(245, 247, 250));
            resultSearchPanel.add(new JLabel("Enter Roll Number:"));
            resultSearchPanel.add(resultRollField);
            resultSearchPanel.add(resultSearchButton);

            JLabel resultStudentName = new JLabel("Student: -");
            JLabel resultStudentRoll = new JLabel("Roll Number: -");
            JLabel resultStudentCourse = new JLabel("Course: -");

            JPanel resultStudentInfo = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 20, 8)
            );
            resultStudentInfo.setBackground(new Color(245, 247, 250));
            resultStudentInfo.add(resultStudentName);
            resultStudentInfo.add(resultStudentRoll);
            resultStudentInfo.add(resultStudentCourse);

            JPanel resultsTopPanel = new JPanel(new BorderLayout(5, 5));
            resultsTopPanel.setBackground(new Color(245, 247, 250));
            resultsTopPanel.add(resultsHeading, BorderLayout.NORTH);

            JPanel resultsTopDetails = new JPanel(new BorderLayout());
            resultsTopDetails.setBackground(new Color(245, 247, 250));
            resultsTopDetails.add(resultSearchPanel, BorderLayout.NORTH);
            resultsTopDetails.add(resultStudentInfo, BorderLayout.SOUTH);
            resultsTopPanel.add(resultsTopDetails, BorderLayout.CENTER);

            String[] resultColumns = {
                "Subject", "Total Marks", "Obtained Marks", "Percentage", "Status"
            };

            DefaultTableModel resultModel = new DefaultTableModel(resultColumns, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

            JTable resultTable = new JTable(resultModel);
            resultTable.setRowHeight(28);
            JScrollPane resultScrollPane = new JScrollPane(resultTable);

            JLabel resultTotals = new JLabel(
                "Total: 0 / 0     Percentage: 0.00%     Final Result: -"
            );
            resultTotals.setFont(new Font("Arial", Font.BOLD, 16));

            final String[] marksheetContent = {null};

            JButton printMarksheetButton = new JButton("Print Marksheet");
            printMarksheetButton.setEnabled(false);

            JPanel resultBottomPanel = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 15, 8)
            );
            resultBottomPanel.setBackground(new Color(245, 247, 250));
            resultBottomPanel.add(resultTotals);
            resultBottomPanel.add(printMarksheetButton);

            // PRINT MARKSHEET
            printMarksheetButton.addActionListener(e -> {

                if (marksheetContent[0] == null) {
                    JOptionPane.showMessageDialog(
                        frame, "Please search a student with available marks first!"
                    );
                    return;
                }

                JTextArea printArea = new JTextArea(marksheetContent[0]);
                printArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
                printArea.setMargin(new Insets(20, 20, 20, 20));

                try {
                    boolean printed = printArea.print();

                    if (printed) {
                        JOptionPane.showMessageDialog(
                            frame, "Marksheet sent to printer successfully!"
                        );
                    }
                } catch (java.awt.print.PrinterException ex) {
                    JOptionPane.showMessageDialog(
                        frame, "Printing Error: " + ex.getMessage()
                    );
                }
            });

            resultsPanel.add(resultsTopPanel, BorderLayout.NORTH);
            resultsPanel.add(resultScrollPane, BorderLayout.CENTER);
            resultsPanel.add(resultBottomPanel, BorderLayout.SOUTH);

            // SEARCH AND CALCULATE STUDENT RESULT
            resultSearchButton.addActionListener(e -> {

                String roll = resultRollField.getText().trim();

                resultModel.setRowCount(0);
                resultStudentName.setText("Student: -");
                resultStudentRoll.setText("Roll Number: -");
                resultStudentCourse.setText("Course: -");
                resultTotals.setText(
                    "Total: 0 / 0     Percentage: 0.00%     Final Result: -"
                );

                marksheetContent[0] = null;
                printMarksheetButton.setEnabled(false);

                if (roll.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please enter Roll Number!");
                    return;
                }

                String studentSql = "SELECT id, name, roll_number, course "
                    + "FROM students WHERE roll_number = ?";

                try (
                    Connection con = DatabaseConnection.getConnection();
                    PreparedStatement studentPs = con.prepareStatement(studentSql)
                ) {
                    studentPs.setString(1, roll);

                    try (ResultSet studentRs = studentPs.executeQuery()) {

                        if (!studentRs.next()) {
                            JOptionPane.showMessageDialog(frame, "Student Not Found!");
                            return;
                        }

                        int studentId = studentRs.getInt("id");

                        resultStudentName.setText(
                            "Student: " + studentRs.getString("name")
                        );
                        resultStudentRoll.setText(
                            "Roll Number: " + studentRs.getString("roll_number")
                        );
                        resultStudentCourse.setText(
                            "Course: " + studentRs.getString("course")
                        );

                        String studentNameForPrint = studentRs.getString("name");
                        String studentRollForPrint = studentRs.getString("roll_number");
                        String studentCourseForPrint = studentRs.getString("course");

                        StringBuilder marksheet = new StringBuilder();

                        marksheet.append("          STUDENT RESULT MANAGEMENT SYSTEM\n");
                        marksheet.append("                    STUDENT MARKSHEET\n");
                        marksheet.append("------------------------------------------------------------\n");
                        marksheet.append("Student Name : ").append(studentNameForPrint).append("\n");
                        marksheet.append("Roll Number  : ").append(studentRollForPrint).append("\n");
                        marksheet.append("Course       : ").append(studentCourseForPrint).append("\n");
                        marksheet.append("------------------------------------------------------------\n");
                        marksheet.append(String.format(
                            "%-20s %10s %12s %12s\n",
                            "Subject", "Total", "Obtained", "Percentage"
                        ));
                        marksheet.append("------------------------------------------------------------\n");

                        String marksSql = "SELECT subject, total_marks, obtained_marks "
                            + "FROM marks WHERE student_id = ? ORDER BY subject";

                        try (PreparedStatement marksPs = con.prepareStatement(marksSql)) {

                            marksPs.setInt(1, studentId);

                            try (ResultSet marksRs = marksPs.executeQuery()) {

                                int grandTotal = 0;
                                int grandObtained = 0;
                                int subjectCount = 0;
                                boolean allSubjectsPassed = true;

                                while (marksRs.next()) {

                                    String subject = marksRs.getString("subject");
                                    int total = marksRs.getInt("total_marks");
                                    int obtained = marksRs.getInt("obtained_marks");

                                    double percentage = (obtained * 100.0) / total;
                                    boolean passed = (obtained * 100L) >= (total * 33L);

                                    String status = passed ? "PASS" : "FAIL";

                                    resultModel.addRow(new Object[] {
                                        subject,
                                        total,
                                        obtained,
                                        String.format("%.2f%%", percentage),
                                        status
                                    });

                                    marksheet.append(String.format(
                                        "%-20s %10d %12d %11.2f%%\n",
                                        subject, total, obtained, percentage
                                    ));

                                    grandTotal += total;
                                    grandObtained += obtained;
                                    subjectCount++;

                                    if (!passed) {
                                        allSubjectsPassed = false;
                                    }
                                }

                                if (subjectCount == 0) {
                                    resultTotals.setText(
                                        "No marks have been entered for this student yet."
                                    );

                                    JOptionPane.showMessageDialog(
                                        frame,
                                        "Student found, but no marks are available yet."
                                    );
                                    return;
                                }

                                double overallPercentage =
                                    (grandObtained * 100.0) / grandTotal;

                                String finalResult =
                                    allSubjectsPassed ? "PASS" : "FAIL";

                                resultTotals.setText(
                                    "Total: " + grandObtained + " / " + grandTotal
                                    + "     Percentage: "
                                    + String.format("%.2f%%", overallPercentage)
                                    + "     Final Result: " + finalResult
                                    + "     (Minimum 33% in every subject)"
                                );

                                marksheet.append(
                                    "------------------------------------------------------------\n"
                                );
                                marksheet.append("TOTAL         : ")
                                    .append(grandObtained)
                                    .append(" / ").append(grandTotal).append("\n");
                                marksheet.append("PERCENTAGE    : ")
                                    .append(String.format("%.2f%%", overallPercentage))
                                    .append("\n");
                                marksheet.append("FINAL RESULT  : ")
                                    .append(finalResult).append("\n");
                                marksheet.append(
                                    "PASS CRITERIA : Minimum 33% in every subject\n"
                                );
                                marksheet.append(
                                    "------------------------------------------------------------\n"
                                );
                                marksheet.append(
                                    "              Generated by Student Result Management System\n"
                                );

                                marksheetContent[0] = marksheet.toString();
                                printMarksheetButton.setEnabled(true);
                            }
                        }
                    }

                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(
                        frame, "Database Error: " + ex.getMessage()
                    );
                }
            });

            // ADD ALL SCREENS
            content.add(dashboardPanel, "DASHBOARD");
            content.add(addStudentPanel, "ADD_STUDENT");
            content.add(viewStudentPanel, "VIEW_STUDENTS");
            content.add(editPanel, "EDIT_STUDENT");
            content.add(deletePanel, "DELETE_STUDENT");
            content.add(manageMarksPanel, "MANAGE_MARKS");
            content.add(resultsPanel, "VIEW_RESULTS");

            // SIDEBAR ACTIONS
            dashboard.addActionListener(e -> {
                loadDashboardStats.run();
                cardLayout.show(content, "DASHBOARD");
            });

            addStudent.addActionListener(e ->
                cardLayout.show(content, "ADD_STUDENT")
            );

            viewStudents.addActionListener(e -> {
                loadStudents.run();
                cardLayout.show(content, "VIEW_STUDENTS");
            });

            editStudent.addActionListener(e ->
                cardLayout.show(content, "EDIT_STUDENT")
            );

            deleteStudent.addActionListener(e ->
                cardLayout.show(content, "DELETE_STUDENT")
            );

            manageMarks.addActionListener(e ->
                cardLayout.show(content, "MANAGE_MARKS")
            );

            viewResults.addActionListener(e ->
                cardLayout.show(content, "VIEW_RESULTS")
            );

            refreshButton.addActionListener(e ->
                loadStudents.run()
            );

            // MAIN WINDOW
            frame.add(header, BorderLayout.NORTH);
            frame.add(sidebar, BorderLayout.WEST);
            frame.add(content, BorderLayout.CENTER);

            frame.setVisible(true);

            loadDashboardStats.run();
        });
    }
}
