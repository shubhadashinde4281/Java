
import java.util.Scanner;

public class Billing_system {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("======Grocery Shop Billing System======");

        String Name;
        int Quantity;
        double Rate, Discount = 0, Total_amount, Final_amount;

        System.out.println("Enter Product Name:");
        Name = sc.nextLine();

        System.out.println("Enter A Quantity:");
        Quantity = sc.nextInt();

        System.out.println("Enter A Rate:");
        Rate = sc.nextDouble();

        Total_amount = Rate * Quantity;

        if (Total_amount >= 2000) {
            Discount = Total_amount * 0.10;
        }

        Final_amount = Total_amount - Discount;

        System.out.println("======Final Bill======");
        System.out.println("Product Name     : " + Name);
        System.out.println("Product Quantity : " + Quantity);
        System.out.println("Product Rate     : Rs. " + Rate);
        System.out.println("Total Amount     : Rs. " + Total_amount);
        System.out.println("Discount         : Rs. " + Discount);

        System.out.println("---------------------------------------");

        System.out.println("Final Amount : Rs. " + Final_amount);
	System.out.println("---------------------------------------");


	System.out.println("Thank You For Visiting!");

        System.out.println("======================================");

        sc.close();
    }
}
