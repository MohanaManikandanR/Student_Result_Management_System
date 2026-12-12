import java.sql.*;
import java.util.*;

public class StudentResultManagement {
    private static final Scanner input = new Scanner(System.in);
    private static final String[] SUBJECTS = {"English", "Mathematics", "Science"};
    private static final String COLUMNS = "student_id, student_name, english, mathematics, science";
    private static final String RULE = "-".repeat(83);

    static class Student {
        private final String id, name;
        private final int[] marks;
        Student(String id, String name, int[] marks) {
            this.id = id; this.name = name; this.marks = marks.clone();
        }
        int total() { return Arrays.stream(marks).sum(); }
        double average() { return total() / 3.0; }
        String grade() {
            for (int m : marks) if (m < 40) return "F";
            double a = average();
            if (a >= 90) return "A+";
            if (a >= 80) return "A";
            if (a >= 70) return "B";
            if (a >= 60) return "C";
            if (a >= 50) return "D";
            return "E";
        }
        void display() {
            System.out.printf(Locale.ROOT, "%-12s %-30s %5d %5d %5d %6d %8.2f %5s%n",
                id, name, marks[0], marks[1], marks[2], total(), average(), grade());
        }
    }
    static String text(String prompt, int max) {
        while (true) {
            System.out.print(prompt);
            String s = input.nextLine().trim();
            if (!s.isEmpty() && s.length() <= max && s.chars().noneMatch(Character::isISOControl)) return s;
            System.out.println("Enter 1 to " + max + " characters without control characters.");
        }
    }
    static int number(String prompt, int min, int max) {
        while (true) {
            try {
                int n = Integer.parseInt(text(prompt, 12));
                if (n >= min && n <= max) return n;
            } catch (NumberFormatException ignored) {}
            System.out.println("Enter an integer from " + min + " to " + max + ".");
        }
    }
    static Student readStudent(String id) {
        String name = text("Name: ", 30);
        int[] marks = new int[3];
        for (int i = 0; i < marks.length; i++) marks[i] = number(SUBJECTS[i] + " mark: ", 0, 100);
        return new Student(id, name, marks);
    }
    static void bindDetails(PreparedStatement ps, Student s) throws SQLException {
        ps.setString(1, s.name);
        for (int i = 0; i < 3; i++) ps.setInt(i + 2, s.marks[i]);
        ps.setString(5, s.id);
    }
    static void add(Connection c, Student s) throws SQLException {
        try (PreparedStatement ps = c.prepareStatement("INSERT INTO students (student_name, english, mathematics, science, student_id) VALUES (?, ?, ?, ?, ?)")) {
            bindDetails(ps, s);
            ps.executeUpdate();
            System.out.println("Student added.");
        }
    }
    static void update(Connection c, Student s) throws SQLException {
        try (PreparedStatement ps = c.prepareStatement("UPDATE students SET student_name=?, english=?, mathematics=?, science=? WHERE student_id=?")) {
            bindDetails(ps, s);
            System.out.println(ps.executeUpdate() == 0 ? "No record changed." : "Student updated.");
        }
    }
    static void delete(Connection c, String id) throws SQLException {
        try (PreparedStatement ps = c.prepareStatement("DELETE FROM students WHERE student_id=?")) {
            ps.setString(1, id);
            System.out.println(ps.executeUpdate() == 0 ? "Student not found." : "Student deleted.");
        }
    }
    static List<Student> find(Connection c, String id) throws SQLException {
        String sql = "SELECT " + COLUMNS + " FROM students" + (id == null ? " ORDER BY student_id" : " WHERE student_id=?");
        List<Student> rows = new ArrayList<>();
        try (PreparedStatement ps = c.prepareStatement(sql)) {
            if (id != null) ps.setString(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) rows.add(new Student(rs.getString(1), rs.getString(2), new int[]{rs.getInt(3), rs.getInt(4), rs.getInt(5)}));
            }
        }
        return rows;
    }
    static void display(List<Student> students) {
        if (students.isEmpty()) { System.out.println("No records found."); return; }
        System.out.println(RULE);
        System.out.printf("%-12s %-30s %5s %5s %5s %6s %8s %5s%n", "ID", "Name", "Eng", "Math", "Sci", "Total", "Average", "Grade");
        System.out.println(RULE);
        students.forEach(Student::display);
        System.out.println(RULE);
        System.out.println("Records: " + students.size());
    }
    static void report(Connection c) throws SQLException {
        String sql = "SELECT COUNT(*) AS student_count, SUM(english+mathematics+science) AS total_marks, AVG((english+mathematics+science)/3.0) AS class_average, MAX(english+mathematics+science) AS highest_total FROM students";
        try (PreparedStatement ps = c.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                int count = rs.getInt("student_count");
                if (count == 0) { System.out.println("No records to analyse."); return; }
                System.out.printf(Locale.ROOT, "Students: %d%nCombined total: %d%nClass average: %.2f%nHighest total: %d%n", count, rs.getLong("total_marks"), rs.getDouble("class_average"), rs.getInt("highest_total"));
            }
        }
    }
    public static void main(String[] args) {
        try (Connection c = DatabaseConnection.open()) {
            System.out.println("Connected to MySQL.");
            while (true) {
                System.out.println("\nSTUDENT RESULT MANAGEMENT SYSTEM\n1. Add\n2. Update\n3. Delete\n4. Search\n5. View all\n6. Class report\n7. Exit");
                int choice = number("Choice: ", 1, 7);
                if (choice == 7) break;
                try {
                    if (choice == 5) { display(find(c, null)); continue; }
                    if (choice == 6) { report(c); continue; }
                    String id = text("Student ID: ", 12);
                    if (choice == 1) {
                        if (!find(c, id).isEmpty()) System.out.println("ID already exists.");
                        else add(c, readStudent(id));
                    } else if (choice == 2) {
                        if (find(c, id).isEmpty()) System.out.println("Student not found.");
                        else update(c, readStudent(id));
                    } else if (choice == 3) delete(c, id);
                    else display(find(c, id));
                } catch (SQLException e) { System.err.println("Database operation failed: " + e.getMessage()); }
            }
        } catch (SQLException e) { System.err.println("Database connection failed: " + e.getMessage()); }
        catch (NoSuchElementException e) { System.out.println("Input ended."); }
    }
}
