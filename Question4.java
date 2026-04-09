
import java.util.*;

class Inventory {

    private String inventoryId;
    private int maximumQuantity;
    private int currentQuantity;
    private int threshold;

    // Constructor
    public Inventory(String id, int max, int current, int threshold) {
        this.inventoryId = id;
        this.maximumQuantity = max;
        this.currentQuantity = current;
        this.threshold = threshold;
    }

    // Getters
    public String getInventoryId() {
        return inventoryId;
    }

    public int getThreshold() {
        return threshold;
    }
}

public class Solution {

    public static Inventory[] Replenish(Inventory[] arr, int limit) {

        // Step 1: count matching objects
        int count = 0;
        for (Inventory i : arr) {
            if (limit >= i.getThreshold()) {
                count++;
            }
        }

        // Step 2: create result array
        Inventory[] result = new Inventory[count];

        // Step 3: store matching objects
        int index = 0;
        for (Inventory i : arr) {
            if (limit >= i.getThreshold()) {
                result[index++] = i;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Inventory[] arr = new Inventory[4];

        for (int i = 0; i < 4; i++) {
            String id = sc.nextLine();
            int max = sc.nextInt();
            int current = sc.nextInt();
            int threshold = sc.nextInt();
            sc.nextLine();

            arr[i] = new Inventory(id, max, current, threshold);
        }

        int limit = sc.nextInt();

        Inventory[] result = Replenish(arr, limit);

        for (Inventory i : result) {

            int t = i.getThreshold();

            if (t > 75) {
                System.out.println(i.getInventoryId() + " Critical Filling");
            } else if (t >= 50 && t <= 75) {
                System.out.println(i.getInventoryId() + " Moderate Filling");
            } else {
                System.out.println(i.getInventoryId() + " Non-Critical Filling");
            }
        }
    }
}
