import java.util.ArrayList;
import java.util.List;

public class ProductServiceImpl implements ProductService {
    private List<Product> products = new ArrayList<>();

    @Override
    public void addProduct(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Sản phẩm không được để trống.");
        }
        products.add(product);
    }

    @Override
    public Product findById(String id) {
        for (Product product : products) {
            if (product.getId().equals(id)) {
                return product;
            }
        }
        throw new IllegalArgumentException("Không tìm thấy sản phẩm có ID " + id + ".");
    }

    @Override
    public void printProducts() {
        if (products.isEmpty()) {
            System.out.println("Chưa có sản phẩm nào.");
            return;
        }
        for (Product product : products) {
            System.out.println(product);
        }
    }
}
