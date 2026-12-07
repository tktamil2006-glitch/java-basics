import java.util.Scanner;
public class atm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int minbalance =1000;
        System.out.println("Enter account balance:");
        double balance = sc.nextDouble();
        System.out.println("Enter withdrawal amount:");
        double amount = sc.nextDouble();
         if (balance < 0 || amount <= 0) {
            System.out.println("Invalid amount");
        } else if (amount > balance) {
            System.out.println("Insufficient funds");
        } else if (balance - amount < minbalance) {
            System.out.println("Minimum balance Rs.1000 must be maintained");
        } else {
            balance = balance - amount;
            System.out.println("Withdrawal successful");
            System.out.println("Remaining balance: Rs. " + balance);
        }
    }
}
