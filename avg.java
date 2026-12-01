import java.util.Scanner;

public class avg {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        for (int i = 1; i <= 5; i++)
            sum += sc.nextInt();
        System.out.println(sum / 5.0);
    }
}
   
