import java.util.Scanner;

public class repeated {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        String n = sc.next();

        for (int i = 0; i < n.length(); i++) {
            int digit = n.charAt(i) - '0';

            for (int j = 1; j <= i + 1; j++) {
                System.out.print(digit);
            }

            System.out.print(" ");
        }
    }
}
