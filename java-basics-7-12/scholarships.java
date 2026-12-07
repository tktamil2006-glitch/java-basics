import java.util.Scanner;

public class scholarships {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter marks:");
        int marks = sc.nextInt();
        System.out.println("attendence % :");
        double percentage = sc.nextDouble();
        System.out.println("family income:");
        double income = sc.nextDouble();
        if (marks < 0 || marks > 100 ||
            percentage < 0 || percentage > 100 ||
            income < 0) {
            System.out.println("Invalid input");
        } else if (marks >= 80 && percentage >= 75 &&
                   income <= 250000) {
            System.out.println("Eligible for scholarship");
        } else {
            System.out.println("Not eligible for scholarship");
        }
    }
}
