import java.util.Scanner;

public class ShoppingcartProject {

    public static void main (String args[]) {

        Scanner scanner = new Scanner (System.in);

        String item;
        double price;
        int quantity;
        char currency = '$';
        double total;

        System.out.println("Enter the item that you would like to purchase :");
        item = scanner.nextLine();

        System.out.println("Enter the Desired pricing of the product :");
        price = scanner.nextDouble();

        System.out.println("Enter the required quantity of the product :");
        quantity = scanner.nextInt();

        total = price * quantity;

        System.out.println("the total amount of the purchase is :" +total+ "\t\nPayment can be made via card at the counter");

        scanner.close();
    }
}

