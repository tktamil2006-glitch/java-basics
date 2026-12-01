import java.util.Scanner;

public class finalbill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Product Category:");
        System.out.println("1. Electronics");
        System.out.println("2. Clothing");
        System.out.println("3. Groceries");

        int category = sc.nextInt();

        System.out.print("Enter Product Price: ");
        double price = sc.nextDouble();

        double discount = 0;

        switch (category) {
            case 1:

                discount = price * 0.10; 
                break;
            case 2:
                discount = price * 0.20; 
                break;
            case 3:
                discount = price * 0.05; 
                break;
            default:
                System.out.println("Invalid Category");
                return;
        }

        double finalBill = price - discount;

        System.out.println("Final Bill Amount (price-discount): " + finalBill);

        sc.close();
    }
}