import java.util.Scanner;
public class operations {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the first number: ");   
        int a = scanner.nextInt();
        System.out.print("Enter the second number: ");
        int b = scanner.nextInt();
        int add = a + b;
        int sub = a - b;
        int product = a * b;
        int div = a / b;
        
        System.out.println("The sum is: " + add);
        System.out.println("The difference is: " + sub);
        System.out.println("The product is: " + product);
        System.out.println("The div is: " + div);
    }
}
