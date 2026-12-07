import java.util.Scanner;
public class onlinedelivery {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter order amount: ");
        double amount = sc.nextDouble();

        System.out.print("Enter delivery distance in km: ");
        double distance = sc.nextDouble();

        System.out.print("Are you a member? (yes/no): ");
        String member = sc.next();
        double charge;

        if (member.equalsIgnoreCase("yes") && amount >= 500) {
            charge = 0;
        } else if (member.equalsIgnoreCase("no") && amount >= 1000) {
            charge = 0;
        } else if (distance <= 5) {
            charge = 30;
        } else if (distance <= 10) {
            charge = 60;
        } else {
            charge = 100;
        }

            System.out.println("Delivery charge: Rs. " + charge);
            System.out.println("Total amount: Rs. " + (amount + charge));
        }
    }

    

