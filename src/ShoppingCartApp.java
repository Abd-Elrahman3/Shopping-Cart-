import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Stream;

public class ShoppingCartApp {
    static void main() {

        int Id;
        String name, Tempcat;
        double price;
        Category cat;

        Cart<Product> cart = new Cart<>();

        Scanner in = new Scanner(System.in);

        System.out.print("Enter the number of products: ");
        int numOfProducts = in.nextInt();


        while(numOfProducts > 0) {
            System.out.print("Enter the Id of the product: ");
            Id = in.nextInt();
            in.nextLine();
            System.out.print("Enter the name of the product: ");
            name = in.nextLine();
            System.out.print("Enter the price of the product: ");
            price = in.nextDouble();
            in.nextLine();
            System.out.print("Enter the category of the product (Electronics, Food, Cloths): ");
            Tempcat = in.nextLine().toUpperCase();
            if (Tempcat.equals("ELECTRONICS")) cat = Category.ELECTRONICS;
            else if (Tempcat.equals("FOOD")) cat = Category.FOOD;
            else cat = Category.CLOTHING;

            Product product;
            try {
                product = new Product(Id, name, price, cat);
                cart.addItem(product);
                numOfProducts--;
            }
            catch (IllegalArgumentException e) {
                System.out.println(e);
            }
            catch (InvalidPriceException e) {
                System.out.println(e);
            }


        }
        System.out.println(cart.toString());
        System.out.println();

        System.out.println("Products with price greater than 1000: ");
        System.out.println("====================================================");

        cart.stream().filter(n -> n.price() > 1000).forEach(n -> System.out.println(n));

        System.out.println("====================================================");

        System.out.println("Electronic Products: ");
        System.out.println("====================================================");

        cart.stream().filter(n -> n.category() == Category.ELECTRONICS).forEach(n -> System.out.println(n));

        System.out.println("====================================================");


        double totalPrice = cart.stream().map(n -> n.price()).reduce(0.0, (c, e) -> c+e);
        System.out.println("Total Price: $" + totalPrice);

        System.out.println("====================================================");


        System.out.println("Products sorted by the price: ");
        System.out.println("====================================================");
        cart.stream().sorted(Comparator.comparingDouble(n -> n.price())).forEach(n -> System.out.println(n));

        in.close();

    }
}