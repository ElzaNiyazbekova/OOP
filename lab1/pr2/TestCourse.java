public class TestCourse {
    public static void main(String[] args) {

        UniversityCourse course1 =
                new UniversityCourse(
                        "CSCI2105",
                        "OOP",
                        3,
                        UniversityCourse.Level.BACHELOR
                );

        course1.changeCredits(4);
        course1.displayCourseInfo();

        UniversityCourse.showTotalCourses();
    }
}
