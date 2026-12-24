
import java.util.Scanner;

public class WaterTank {

    static int calculateRefill(int water, int refill) {

        water = water + refill;

        if (water > 100) {
            water = 100;
        }

        return water;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter initial water: ");
        int water = sc.nextInt();

        System.out.print("Enter number of days: ");
        int days = sc.nextInt();

        System.out.print("Enter daily consumption: ");
        int consumption = sc.nextInt();

        System.out.print("Enter minimum level: ");
        int threshold = sc.nextInt();

        System.out.print("Enter refill quantity: ");
        int refill = sc.nextInt();

        int count = 0;

        for (int i = 1; i <= days; i++) {

            water = water - consumption;

            if (water <= threshold) {

                water = calculateRefill(water, refill);

                count++;
            }
        }

        System.out.println("Remaining Water: " + water);
        System.out.println("Total Refills: " + count);

        sc.close();
    }
}