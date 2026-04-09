
import java.util.*;

class Course {

    private int courseId;
    private String courseName;
    private int duration;

    public Course(int courseId, String courseName, int duration) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.duration = duration;
    }

    public int getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public int getDuration() {
        return duration;
    }
}

class Student {

    private int studentId;
    private String name;
    private double marks;
    private Course course;

    public Student(int studentId, String name, double marks, Course course) {
        this.studentId = studentId;
        this.name = name;
        this.marks = marks;
        this.course = course;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public double getMarks() {
        return marks;
    }

    public Course getCourse() {
        return course;
    }
}

public class Question9 {

    public static List<Student> findStudentsByCourseName(List<Student> students, String courseName) {
        List<Student> result = new ArrayList<>();

        for (Student s : students) {
            if (s.getCourse().getCourseName().equals(courseName)) {
                result.add(s);
            }
        }

        if (result.isEmpty()) {
            return null;
        }

        return result;
    }

    public static Student findTopScoringStudent(List<Student> students) {
        if (students == null || students.isEmpty()) {
            return null;
        }

        Student topper = students.get(0);

        for (Student s : students) {
            if (s.getMarks() > topper.getMarks()) {
                topper = s;
            }
        }

        return topper;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<Student> students = new ArrayList<>();

        for (int i = 0; i < 4; i++) {
            int courseId = sc.nextInt();
            sc.nextLine();
            String courseName = sc.nextLine();
            int duration = sc.nextInt();

            int studentId = sc.nextInt();
            sc.nextLine();
            String name = sc.nextLine();
            double marks = sc.nextDouble();

            Course course = new Course(courseId, courseName, duration);
            Student student = new Student(studentId, name, marks, course);

            students.add(student);
        }

        sc.nextLine();
        String searchCourseName = sc.nextLine();

        List<Student> result = findStudentsByCourseName(students, searchCourseName);

        if (result == null) {
            System.out.println("Course not found");
        } else {
            for (Student s : result) {
                System.out.println(s.getStudentId());
                System.out.println(s.getName());
            }
        }

        Student topStudent = findTopScoringStudent(students);

        if (topStudent == null) {
            System.out.println("No students available");
        } else {
            System.out.println(topStudent.getStudentId());
            System.out.println(topStudent.getName());
        }

    }
}
