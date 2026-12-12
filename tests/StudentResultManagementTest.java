public class StudentResultManagementTest {
    private static void check(int[] marks, int total, double average, String grade) {
        StudentResultManagement.Student student =
            new StudentResultManagement.Student("TEST", "Demo", marks);
        if (student.total() != total || Math.abs(student.average() - average) > 0.000001
                || !student.grade().equals(grade)) {
            throw new AssertionError("Unexpected result for " + java.util.Arrays.toString(marks));
        }
    }
    public static void main(String[] args) {
        check(new int[]{100,100,100},300,100,"A+");
        check(new int[]{90,90,90},270,90,"A+");
        check(new int[]{85,90,80},255,85,"A");
        check(new int[]{70,70,70},210,70,"B");
        check(new int[]{60,60,60},180,60,"C");
        check(new int[]{50,50,50},150,50,"D");
        check(new int[]{40,40,40},120,40,"E");
        check(new int[]{39,100,100},239,239/3.0,"F");
        check(new int[]{0,0,0},0,0,"F");
        int[] marks = {80,80,80};
        StudentResultManagement.Student student = new StudentResultManagement.Student("T", "Demo", marks);
        marks[0] = 0;
        if (student.total() != 240) throw new AssertionError("Marks array was not copied");
        System.out.println("10 unit checks passed.");
    }
}
