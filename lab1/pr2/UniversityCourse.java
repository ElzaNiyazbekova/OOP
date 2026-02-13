public class UniversityCourse {

    public enum Level {
        BACHELOR, MASTER, PHD
    }

    private static int totalCourses = 0;

    public static final String UNIVERSITY_NAME = "KBTU";

    private final String courseCode;

    private String courseName;
    private int credits;
    private Level level;

    {
        totalCourses++;
    }

    public UniversityCourse(String courseCode, String courseName, int credits, Level level) {
        this.courseCode = courseCode;   
        this.courseName = courseName;   
        this.credits = credits;
        this.level = level;
    }

    public void changeCredits(int credits) {
        this.credits = credits;
    }

    public  String getCourseCode() {
        return courseCode;
    }

    public void displayCourseInfo() {
        System.out.println("University: " + UNIVERSITY_NAME);
        System.out.println("Course Code: " + courseCode);
        System.out.println("Course Name: " + courseName);
        System.out.println("Credits: " + credits);
        System.out.println("Level: " + level);
    }

    public static void showTotalCourses() {
        System.out.println("Total courses created: " + totalCourses);
    }
}
