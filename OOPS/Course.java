public class Course {

    String coursename;
    int enrolledstudents;
    static int maxcapacity;

    public void enrollstudent(String studentname) {
        System.out.println("Enrolling student: " + studentname);
    }

    public void unenrollstudent(String studentname) {
        System.out.println("Unenrolling student: " + studentname);
    }

    static void maxcapacityy(int capacity) {
        maxcapacity = capacity;
    }

    public static void main(String[] args) {
        Course c1 = new Course();
        c1.coursename = "java";
        c1.enrolledstudents = 25;
        c1.enrollstudent("abhi");
        c1.unenrollstudent("abhi");
        Course.maxcapacityy(25);
        System.out.println("max capacity of students are: " + maxcapacity);
    }
}
