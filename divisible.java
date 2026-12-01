import java.util.Scanner;
public class divisible  {
    public static void main(String[] args) {
        int n = new Scanner(System.in).nextInt();
        if (n % 5 == 0 && n % 11 == 0)
            System.out.println("Yes");
        else
            System.out.println("No");
    }
}