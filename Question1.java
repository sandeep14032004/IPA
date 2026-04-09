
import java.util.*;

class TravelAgencies {

    private int regNo;
    private String agencyName;
    private String packageType;
    private int price;
    private boolean flightFacility;

    // Constructor
    public TravelAgencies(int regNo, String agencyName, String packageType, int price, boolean flightFacility) {
        this.regNo = regNo;
        this.agencyName = agencyName;
        this.packageType = packageType;
        this.price = price;
        this.flightFacility = flightFacility;
    }

    // Getters
    public int getRegNo() {
        return regNo;
    }

    public String getAgencyName() {
        return agencyName;
    }

    public String getPackageType() {
        return packageType;
    }

    public int getPrice() {
        return price;
    }

    public boolean isFlightFacility() {
        return flightFacility;
    }
}

public class Question1 {

    // Method 1
    public static int findAgencyWithHighestPackagePrice(TravelAgencies[] arr) {
        int max = 0;
        for (TravelAgencies t : arr) {
            if (t.getPrice() > max) {
                max = t.getPrice();
            }
        }
        return max;
    }

    // Method 2
    public static TravelAgencies agencyDetailsForGivenIdAndType(TravelAgencies[] arr, int regNo, String packageType) {
        for (TravelAgencies t : arr) {
            if (t.getRegNo() == regNo
                    && t.getPackageType().equalsIgnoreCase(packageType)
                    && t.isFlightFacility()) {
                return t;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        TravelAgencies[] arr = new TravelAgencies[4];

        for (int i = 0; i < 4; i++) {
            int regNo = sc.nextInt();
            sc.nextLine();
            String name = sc.nextLine();
            String type = sc.nextLine();
            int price = sc.nextInt();
            boolean flight = sc.nextBoolean();

            arr[i] = new TravelAgencies(regNo, name, type, price, flight);
        }

        int searchRegNo = sc.nextInt();
        sc.nextLine();
        String searchType = sc.nextLine();

        // Method calls
        int maxPrice = findAgencyWithHighestPackagePrice(arr);
        System.out.println(maxPrice);

        TravelAgencies result = agencyDetailsForGivenIdAndType(arr, searchRegNo, searchType);

        if (result != null) {
            System.out.println(result.getAgencyName() + ":" + result.getPrice());
        }
    }
}
