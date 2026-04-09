
import java.util.*;

class Institution {

    private int institutionId;
    private String institutionName;
    private int noOfStudentsPlaced;
    private int noOfStudentsCleared;
    private String location;
    private String grade;

    // Constructor (without grade)
    public Institution(int id, String name, int placed, int cleared, String location) {
        this.institutionId = id;
        this.institutionName = name;
        this.noOfStudentsPlaced = placed;
        this.noOfStudentsCleared = cleared;
        this.location = location;
    }

    // Getters
    public String getInstitutionName() {
        return institutionName;
    }

    public int getNoOfStudentsPlaced() {
        return noOfStudentsPlaced;
    }

    public int getNoOfStudentsCleared() {
        return noOfStudentsCleared;
    }

    public String getLocation() {
        return location;
    }

    public String getGrade() {
        return grade;
    }

    // Setter for grade
    public void setGrade(String grade) {
        this.grade = grade;
    }
}

public class Question3 {

    // Method 1
    public static int FindNumClearancedByLoc(Institution[] arr, String location) {
        int sum = 0;

        for (Institution i : arr) {
            if (i.getLocation().equalsIgnoreCase(location)) {
                sum += i.getNoOfStudentsCleared();
            }
        }

        return sum;
    }

    // Method 2
    public static Institution UpdateInstitutionGrade(Institution[] arr, String name) {
        for (Institution i : arr) {
            if (i.getInstitutionName().equalsIgnoreCase(name)) {

                int rating = (i.getNoOfStudentsPlaced() * 100) / i.getNoOfStudentsCleared();

                if (rating >= 80) {
                    i.setGrade("A");
                } else {
                    i.setGrade("B");
                }

                return i;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Institution[] arr = new Institution[4];

        for (int i = 0; i < 4; i++) {
            int id = sc.nextInt();
            sc.nextLine();
            String name = sc.nextLine();
            int placed = sc.nextInt();
            int cleared = sc.nextInt();
            sc.nextLine();
            String location = sc.nextLine();

            arr[i] = new Institution(id, name, placed, cleared, location);
        }

        String searchLocation = sc.nextLine();
        String searchName = sc.nextLine();

        // Method 1
        int result1 = FindNumClearancedByLoc(arr, searchLocation);
        if (result1 > 0) {
            System.out.println(result1);
        } else {
            System.out.println("There are no cleared students in this particular location");
        }

        // Method 2
        Institution result2 = UpdateInstitutionGrade(arr, searchName);
        if (result2 != null) {
            System.out.println(result2.getInstitutionName() + "::" + result2.getGrade());
        } else {
            System.out.println("No Institute is available with the specified name");
        }
    }
}
