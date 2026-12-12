import java.io.*;
import java.nio.file.*;
import java.util.*;

public class StudentResultManagement {
    static final Scanner input = new Scanner(System.in);
    static final Map<String, Student> students = new LinkedHashMap<>();
    static final Path FILE = Paths.get("students.tsv");
    static final String[] SUBJECTS = {"English", "Mathematics", "Science"};

    static class Student {
        private final String id;
        private final String name;
        private final int[] marks;
        Student(String id, String name, int[] marks) {
            this.id = id; this.name = name; this.marks = marks.clone();
        }
        int total() { return Arrays.stream(marks).sum(); }
        double average() { return (double) total() / marks.length; }
        String grade() {
            for (int mark : marks) if (mark < 40) return "F";
            double avg = average();
            if (avg >= 90) return "A+";
            if (avg >= 80) return "A";
            if (avg >= 70) return "B";
            if (avg >= 60) return "C";
            if (avg >= 50) return "D";
            return "E";
        }
        void display() {
            System.out.printf(Locale.ROOT, "%s | %s | %s | Total: %d | Average: %.2f | Grade: %s%n",
                id, name, Arrays.toString(marks), total(), average(), grade());
        }
        String record() {
            return id + "\t" + name + "\t" + marks[0] + "\t" + marks[1] + "\t" + marks[2];
        }
    }
    static String text(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = input.nextLine().trim();
            if (!s.isEmpty() && !s.contains("\t")) return s;
            System.out.println("Enter non-empty text without tabs.");
        }
    }
    static int number(String prompt, int min, int max) {
        while (true) {
            try {
                int n = Integer.parseInt(text(prompt));
                if (n >= min && n <= max) return n;
            } catch (NumberFormatException ignored) { }
            System.out.println("Enter an integer from " + min + " to " + max + ".");
        }
    }
    static Student readStudent(String id) {
        String name = text("Name: ");
        int[] marks = new int[SUBJECTS.length];
        for (int i = 0; i < marks.length; i++) marks[i] = number(SUBJECTS[i] + " mark: ", 0, 100);
        return new Student(id, name, marks);
    }
    static void load() throws IOException {
        if (!Files.exists(FILE)) return;
        for (String line : Files.readAllLines(FILE)) {
            String[] p = line.split("\t", -1);
            try {
                if (p.length != 5 || p[0].isEmpty() || p[1].isEmpty()) throw new IllegalArgumentException();
                int[] marks = {Integer.parseInt(p[2]), Integer.parseInt(p[3]), Integer.parseInt(p[4])};
                for (int m : marks) if (m < 0 || m > 100) throw new IllegalArgumentException();
                if (students.containsKey(p[0])) throw new IllegalArgumentException();
                students.put(p[0], new Student(p[0], p[1], marks));
            } catch (IllegalArgumentException e) { throw new IOException("Invalid student record; check " + FILE); }
        }
    }
    static void save() throws IOException {
        List<String> lines = new ArrayList<>();
        for (Student s : students.values()) lines.add(s.record());
        Path temp = Paths.get("students.tmp");
        Files.write(temp, lines);
        Files.move(temp, FILE, StandardCopyOption.REPLACE_EXISTING);
    }
    public static void main(String[] args) {
        try {
            load();
            while (true) {
                System.out.println("\n1. Add  2. Update  3. Delete  4. Search  5. View all  6. Exit");
                int choice = number("Choice: ", 1, 6);
                if (choice == 6) break;
                if (choice == 5) {
                    if (students.isEmpty()) System.out.println("No records.");
                    else students.values().forEach(Student::display);
                    continue;
                }
                String id = text("Student ID: ");
                if (choice == 1) {
                    if (students.containsKey(id)) { System.out.println("ID already exists."); continue; }
                    students.put(id, readStudent(id));
                    save(); System.out.println("Student added.");
                } else if (!students.containsKey(id)) {
                    System.out.println("Student not found.");
                } else if (choice == 2) {
                    students.put(id, readStudent(id)); save(); System.out.println("Student updated.");
                } else if (choice == 3) {
                    students.remove(id); save(); System.out.println("Student deleted.");
                } else students.get(id).display();
            }
        } catch (IOException e) { System.err.println("File error: " + e.getMessage()); }
        catch (NoSuchElementException e) { System.out.println("Input ended."); }
    }
}
