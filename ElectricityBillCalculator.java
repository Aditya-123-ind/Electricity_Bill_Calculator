import java.util.Scanner;

/**
 * Electricity Bill Calculator
 * Shows: if-else-if ladder, relational operators, logical operators, double.
 *
 * Slab rates:  first 50 units 3.75 | 51-100 5.50 | 101-200 6.50
 *              201-400 7.50     | above 400 8.00
 * Fixed charge: Domestic 50 | Commercial 150 | Industrial 500
 * Duty: 5% of (energy + fixed). Surcharge: 2% if the bill is above 5000.
 */
public class ElectricityBillCalculator {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Consumer name : ");
        String name = sc.nextLine();

        System.out.print("Units used    : ");
        double units = sc.nextDouble();

        System.out.print("Type (1=Domestic 2=Commercial 3=Industrial) : ");
        int type = sc.nextInt();

        // Logical OR + relational operators: stop on bad input.
        if (units < 0 || type < 1 || type > 3) {
            System.out.println("Invalid input.");
            return;
        }

        // If-else-if ladder: energy charge from the slab rates (double).
        double energy;
        if (units <= 50) {
            energy = units * 3.75;
        } else if (units <= 100) {
            energy = 50 * 3.75 + (units - 50) * 5.50;
        } else if (units <= 200) {
            energy = 50 * 3.75 + 50 * 5.50 + (units - 100) * 6.50;
        } else if (units <= 400) {
            energy = 50 * 3.75 + 50 * 5.50 + 100 * 6.50 + (units - 200) * 7.50;
        } else {
            energy = 50 * 3.75 + 50 * 5.50 + 100 * 6.50 + 200 * 7.50
                   + (units - 400) * 8.00;
        }

        // If-else-if-else ladder: fixed charge by connection type.
        double fixed;
        if (type == 1) {
            fixed = 50;
        } else if (type == 2) {
            fixed = 150;
        } else {
            fixed = 500;
        }

        double base = energy + fixed;
        double duty = base * 0.05;          // 5% duty

        // Logical AND: both conditions must be true.
        double surcharge = 0;
        if (base > 5000 && units > 400) {
            surcharge = base * 0.02;        // extra 2%
        }

        double total = base + duty + surcharge;

        System.out.printf("%n--- BILL for %s ---%n", name);
        System.out.printf("Units        : %.2f%n", units);
        System.out.printf("Energy charge: Rs. %.2f%n", energy);
        System.out.printf("Fixed charge : Rs. %.2f%n", fixed);
        System.out.printf("Duty         : Rs. %.2f%n", duty);
        System.out.printf("Surcharge    : Rs. %.2f%n", surcharge);
        System.out.printf("Total payable: Rs. %.2f%n", total);

        sc.close();
    }
}
