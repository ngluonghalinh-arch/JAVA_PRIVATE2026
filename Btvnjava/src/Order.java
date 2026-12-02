public class Order {
    private String id;
    private Customer customer;
    private Product product;
    private int quantity;

    public Order(String id, Customer customer, Product product, int quantity) {
        setId(id);
        setCustomer(customer);
        setProduct(product);
        setQuantity(quantity);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("ID đơn hàng không được để trống.");
        }
        this.id = id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        if (customer == null) {
            throw new IllegalArgumentException("Đơn hàng phải có khách hàng.");
        }
        this.customer = customer;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Đơn hàng phải có sản phẩm.");
        }
        this.product = product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Số lượng phải lớn hơn 0.");
        }
        this.quantity = quantity;
    }

    public double getTotal() {
        return product.getPrice() * quantity;
    }

    @Override
    public String toString() {
        return id + " | KH: " + customer.getId() + " - " + customer.getName()
                + " | SP: " + product.getId() + " - " + product.getName()
                + " | SL: " + quantity + " | Tổng: " + getTotal();
    }
}
