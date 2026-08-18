public record Product(int ID, String name, double price, Category category) {

    public Product {
        if (price <= 0) {
            throw new InvalidPriceException("The price should be greater than 0");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("The name of the product cannot be empty..!");
        }
    }
}
