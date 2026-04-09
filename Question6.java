
import java.util.*;

class Course {

    private int courseId;
    private String courseName;
    private String courseAdmin;
    private int quiz;
    private int handson;

    public Course(int courseId, String courseName, String courseAdmin, int quiz, int handson) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.courseAdmin = courseAdmin;
        this.quiz = quiz;
        this.handson = handson;
    }

    public int getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getCourseAdmin() {
        return courseAdmin;
    }

    public int getQuiz() {
        return quiz;
    }

    public int getHandson() {
        return handson;
    }
}

public class Question6 {

    public static int findAvgOfQuizByAdmin(Course[] arr, String courseAdmin) {
        int count = 0;
        int sum = 0;

        for (Course c : arr) {
            if (c.getCourseAdmin().equalsIgnoreCase(courseAdmin)) {
                count++;
                sum += c.getQuiz();
            }
        }

        if (count == 0) {
            return 0;
        }

        return sum / count;
    }

    public static Course[] sortCourseByHandsOn(Course[] arr, int handson) {

        int count = 0;

        for (Course c : arr) {
            if (c.getHandson() < handson) {
                count++;
            }
        }
        if (count == 0) {
            return null;
        }
        Course[] result = new Course[count];
        int index = 0;
        for (Course c : arr) {
            if (c.getHandson() < handson) {
                result[index] = c;
                index++;
            }
        }
        for (int i = 0; i < result.length - 1; i++) {
            for (int j = 0; j < result.length - i - 1; j++) {
                if (result[j].getHandson() > result[j + 1].getHandson()) {
                    Course temp = result[j];
                    result[j] = result[j + 1];
                    result[j + 1] = temp;
                }
            }
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Course[] arr = new Course[4];

        for (int i = 0; i < 4; i++) {
            int courseId = sc.nextInt();
            sc.nextLine();
            String courseName = sc.nextLine();
            String courseAdmin = sc.nextLine();   // FIXED
            int quiz = sc.nextInt();
            int handson = sc.nextInt();
            sc.nextLine();

            arr[i] = new Course(courseId, courseName, courseAdmin, quiz, handson);
        }

        String adminInput = sc.nextLine();
        int handsonLimit = sc.nextInt();

        int avg = findAvgOfQuizByAdmin(arr, adminInput);

        if (avg > 0) {
            System.out.println(avg);
        } else {
            System.out.println("No Course found");
        }

        Course[] res = sortCourseByHandsOn(arr, handsonLimit);

        if (res != null) {
            for (Course c : res) {
                System.out.println(c.getCourseName());
            }
        } else {
            System.out.println("No Course found with mentioned attribute.");
        }
    }
}
