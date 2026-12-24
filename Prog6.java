import java.util.Scanner;

public class UtilityBilling {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter reading for Billing Cycle 1: ");
            String r1 = sc.nextLine();

            System.out.print("Enter reading for Billing Cycle 2: ");
            String r2 = sc.nextLine();

            System.out.print("Enter reading for Billing Cycle 3: ");
            String r3 = sc.nextLine();

            Integer units1 = Integer.valueOf(r1);
            Integer units2 = Integer.valueOf(r2);
            Integer units3 = Integer.valueOf(r3);

            int total = units1 + units2 + units3;
            double average = total / 3.0;

            System.out.println("\n----- BILLING METRICS -----");
            System.out.println("Cycle 1 Units : " + units1);
            System.out.println("Cycle 2 Units : " + units2);
            System.out.println("Cycle 3 Units : " + units3);
            System.out.println("Total Units Consumed = " + total);
            System.out.println("Average Usage = " + average);

        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter valid numeric readings.");

        } catch (Exception e) {
            System.out.println("An unexpected error occurred.");
        }

        sc.close();
    }
}