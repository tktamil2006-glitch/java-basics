import java.util.Scanner;
public class Employee {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter monthly salary:");
        double salary = sc.nextDouble();
        System.out.println("Enter number of working days:");
        int days = sc.nextInt();
        System.out.println("Enter days attended:");
        int attendence = sc.nextInt();
         if (salary < 0 || days <= 0 ||
            attendence < 0 || attendence > days) {
            System.out.println("Invalid input");
        } else {
            double payableSalary =
                (salary / days) * attendence;
                System.out.println(payableSalary);
        }

    }
}
