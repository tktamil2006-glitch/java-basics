import java.util.Scanner;

public class GCD {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        /*12 → Factors: 1, 2, 3, 4, 6, 12 
        18 → Factors: 1, 2, 3, 6, 9, 18 
        Common Factors: 1, 2, 3, 6 
        Greatest Common Divisor = 6 */

        System.out.println("GCD (gratest common digit) = " + a);
    }
}