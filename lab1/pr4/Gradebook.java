import java.util.ArrayList;
import java.util.List;

public class Gradebook {

    private Course course;
    private ArrayList<Student> students = new ArrayList<>();

    public Gradebook(Course course) {
        this.course = course;
    }

    public void addStudent(Student s) {
        students.add(s);
    }

    public void displayMessage() {
        System.out.println("Welcome to the grade book for " + course.getName());
    }

    public double determineClassAverage() {
        if (students.isEmpty()) return 0;
        int sum = 0;
        for (Student s : students) {
            sum += s.getGrade();
        }
        return (double) sum / students.size();
    }

    public int getHighestGrade() {
        if (students.isEmpty()) return 0;
        int max = students.get(0).getGrade();
        for (Student s : students) {
            if (s.getGrade() > max) max = s.getGrade();
        }
        return max;
    }

    public int getLowestGrade() {
        if (students.isEmpty()) return 0;
        int min = students.get(0).getGrade();
        for (Student s : students) {
            if (s.getGrade() < min) min = s.getGrade();
        }
        return min;
    }

    public void displayGradeReport() {
        System.out.println("The Class Average is: " + determineClassAverage());
        System.out.println("Lowest grade is: " + getLowestGrade());
        System.out.println("Highest grade is: " + getHighestGrade());

        int[] dist = new int[11];
        for (Student s : students) {
            dist[s.getGrade() / 10]++;
        }

        for (int i = 0; i < dist.length; i++) {
            if (i == 10)
                System.out.print("100:   ");
            else
                System.out.printf("%02d-%02d: ", i * 10, i * 10 + 9);

            System.out.println("*".repeat(dist[i]));
        }
    }

    public static double calculateAverage(List<Student> students) {
        if (students.isEmpty()) return 0;
        int sum = 0;
        for (Student s : students) {
            sum += s.getGrade();
        }
        return (double) sum / students.size();
    }

    public static int getHighestGrade(List<Student> students) {
        if (students.isEmpty()) return 0;
        int max = students.get(0).getGrade();
        for (Student s : students) {
            if (s.getGrade() > max) max = s.getGrade();
        }
        return max;
    }

    public static int getLowestGrade(List<Student> students) {
        if (students.isEmpty()) return 0;
        int min = students.get(0).getGrade();
        for (Student s : students) {
            if (s.getGrade() < min) min = s.getGrade();
        }
        return min;
    }
}
