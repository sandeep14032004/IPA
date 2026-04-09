
import java.util.*;

class Phone {

    private int phoneId;
    private String os;
    private String brand;
    private int price;

    // Constructor
    public Phone(int phoneId, String os, String brand, int price) {
        this.phoneId = phoneId;
        this.os = os;
        this.brand = brand;
        this.price = price;
    }

    // Getters
    public int getPhoneId() {
        return phoneId;
    }

    public String getOs() {
        return os;
    }

    public String getBrand() {
        return brand;
    }

    public int getPrice() {
        return price;
    }
}

public class Question2 {

    // Method 1
    public static int findPriceForGivenBrand(Phone[] arr, String brand) {
        int sum = 0;

        for (Phone p : arr) {
            if (p.getBrand().equalsIgnoreCase(brand)) {
                sum += p.getPrice();
            }
        }

        return sum;
    }

    // Method 2
    public static Phone getPhoneIdBasedOnOs(Phone[] arr, String os) {
        for (Phone p : arr) {
            if (p.getOs().equalsIgnoreCase(os) && p.getPrice() >= 50000) {
                return p;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Phone[] arr = new Phone[4];

        for (int i = 0; i < 4; i++) {
            int id = sc.nextInt();
            sc.nextLine();
            String os = sc.nextLine();
            String brand = sc.nextLine();
            int price = sc.nextInt();

            arr[i] = new Phone(id, os, brand, price);
        }

        String searchBrand = sc.nextLine();
        String searchOs = sc.nextLine();

        // Method 1
        int result1 = findPriceForGivenBrand(arr, searchBrand);
        if (result1 > 0) {
            System.out.println(result1);
        } else {
            System.out.println("The given Brand is not available");
        }

        // Method 2
        Phone result2 = getPhoneIdBasedOnOs(arr, searchOs);
        if (result2 != null) {
            System.out.println(result2.getPhoneId());
        } else {
            System.out.println("No phones are available with specified os and price range");
        }
    }
}
