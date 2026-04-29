import java.util.ArrayList;
import java.util.List;

public class ProductDAO {
    private List<Product> products = new ArrayList<>();
    private int nextId = 1;

    public void addProduct(Product p) {
        p.setId(nextId);
        products.add(p);
        nextId++;
    }

    public List<Product> getProducts() {
        return new ArrayList<>(products);
    }

    public double getTotalValue() {
        double total = 0;
        for (Product p : products) {
            total += p.getPrice() * p.getQuantity();
        }
        return total;
    }
}
