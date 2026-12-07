import java.util.Scanner;
public class vehicle{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter vehicle type (bike/car/truck): ");
        String type = sc.next().toLowerCase();

        System.out.print("Enter vehicle age in years: ");
        int age = sc.nextInt();

        System.out.print("Enter engine capacity in cc: ");
        int cc = sc.nextInt();

        double premium = 0;
        boolean valid = true;

        switch (type) {
            case "bike":
                premium = 2000;
                if (cc <= 0) valid = false;
                else if (cc > 150) premium *= 1.15;
                break;

            case "car":
                premium = 5000;
                if (cc <= 0) valid = false;
                else if (cc > 1500) premium *= 1.15;
                break;

            case "truck":
                premium = 10000;
                if (cc <= 0) valid = false;
                else if (cc > 2500) premium *= 1.15;
                break;

            default:
                valid = false;
        }

        if (age < 0) {
            valid = false;
        }

        if (!valid) {
            System.out.println("Invalid vehicle details");
        } else {
            if (age > 5) {
                premium *= 1.20;
            }

            System.out.printf("Insurance Premium: Rs. %.2f%n", premium);
        }

        sc.close();
    }
}
