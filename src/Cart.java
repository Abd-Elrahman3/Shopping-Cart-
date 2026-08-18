import java.util.*;
import java.util.stream.Stream;

public class Cart<T> {
    private List<Product> cart;

    public Cart (){
        cart = new ArrayList<>();
    }
    public void addItem(Product product) {
        cart.add(product);
    }

    @Override
    public String toString() {
        String result = "The cart contains: ";
        for (int i = 0; i < cart.toArray().length; i++) {
            Product product = cart.get(i);
            if (i == cart.toArray().length - 1) {
                result = result + product.name();
            }
            else {
                result = result + product.name() + ", ";
            }
        }

        return result;
    }
    public Stream<Product> stream() {
        return cart.stream();
    }
}
