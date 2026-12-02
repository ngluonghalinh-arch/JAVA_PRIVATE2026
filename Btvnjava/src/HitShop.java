import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

public class HitShop {
    private static final String ORDER_FILE = "orders.txt";
    private static final Scanner scanner = new Scanner(System.in);
    private static final ProductService productService = new ProductServiceImpl();
    private static final OrderService orderService = new OrderServiceImpl();
    public static void main(String[] args) {
        int choice = -1;
        do {
            printMenu();
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                choice = -1;
                System.out.println("Lựa chọn phải là số nguyên.");
                continue;
            }
            switch (choice) {
                case 1:
                    try {
                        addOrder();
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 2:
                    orderService.printOrders();
                    break;
                case 3:
                    try {
                        updateOrder();
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 4:
                    try {
                        deleteOrder();
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 5:
                    try {
                        checkExpensive();
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 6:
                    try {
                        payOrder();
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 7:
                    saveOrders();
                    break;
                case 8:
                    readOrders();
                    break;
                case 0:
                    System.out.println("Đã thoát chương trình HitShop.");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ.");
            }
        } while (choice != 0);
        scanner.close();
    }
    private static void printMenu() {
        System.out.println("\n===== HITSHOP - QUẢN LÝ ĐƠN HÀNG =====");
        System.out.println("1. Thêm đơn hàng");
        System.out.println("2. Xem danh sách đơn hàng");
        System.out.println("3. Sửa đơn hàng theo ID");
        System.out.println("4. Xóa đơn hàng theo ID");
        System.out.println("5. Kiểm tra sản phẩm có đắt không");
        System.out.println("6. Thanh toán đơn hàng");
        System.out.println("7. Lưu danh sách đơn hàng ra file");
        System.out.println("8. Đọc danh sách đơn hàng từ file");
        System.out.println("0. Thoát");
        System.out.print("Chọn chức năng: ");
    }
    private static void addOrder() {
        String orderId = readText("Nhập ID đơn hàng: ");
        Customer customer = inputCustomer();
        Product product = inputProduct();
        int quantity = readInt("Nhập số lượng mua: ", "Số lượng mua");
        Order order = new Order(orderId, customer, product, quantity);
        orderService.addOrder(order);
        productService.addProduct(product);
        System.out.println("Thêm đơn hàng thành công!");
    }
    private static void updateOrder() {
        String id = readText("Nhập ID đơn hàng cần sửa: ");
        orderService.updateOrder(id);
    }
    public static void updateOrderDetails(Order order) {
        System.out.println("Thông tin hiện tại: " + order);
        System.out.println("Chọn thông tin cần sửa:");
        System.out.println("1. ID đơn hàng");
        System.out.println("2. Khách hàng");
        System.out.println("3. Sản phẩm");
        System.out.println("4. Số lượng");
        int option = readInt("Lựa chọn: ", "Lựa chọn");
        switch (option) {
            case 1:
                order.setId(readText("Nhập ID đơn hàng mới: "));
                break;
            case 2:
                order.setCustomer(inputCustomer());
                break;
            case 3: {
                Product product = inputProduct();
                order.setProduct(product);
                productService.addProduct(product);
                break;
            }
            case 4:
                order.setQuantity(readInt("Nhập số lượng mới: ", "Số lượng"));
                break;
            default:
                throw new IllegalArgumentException("Lựa chọn không hợp lệ.");
        }
    }
    private static void deleteOrder() {
        String id = readText("Nhập ID đơn hàng cần xóa: ");
        orderService.deleteOrder(id);
    }
    private static void checkExpensive() {
        String id = readText("Nhập ID sản phẩm cần kiểm tra: ");
        Product product = productService.findById(id);
        if (product.isExpensive()) {
            System.out.println("Sản phẩm \"" + product.getName() + "\" là ĐẮT.");
        } else {
            System.out.println("Sản phẩm \"" + product.getName() + "\" là KHÔNG ĐẮT.");
        }
    }
    private static void payOrder() {
        String orderId = readText("Nhập ID đơn hàng cần thanh toán: ");
        System.out.println("Chọn phương thức thanh toán:");
        System.out.println("1. MoMo");
        System.out.println("2. HITBank");
        int method = readInt("Lựa chọn: ", "Lựa chọn");
        PaymentService paymentService;
        if (method == 1) {
            paymentService = new MoMoPaymentService();
        } else if (method == 2) {
            paymentService = new BankPaymentService();
        } else {
            System.out.println("Phương thức thanh toán không hợp lệ.");
            return;
        }
        paymentService.pay(orderId);
    }
    private static void saveOrders() {
        List<Order> orders = orderService.getOrders();
        try (BufferedWriter writer = Files.newBufferedWriter(Path.of(ORDER_FILE), StandardCharsets.UTF_8)) {
            for (Order order : orders) {
                writer.write(order.getId() + "|" + order.getCustomer().getId() + "|"
                        + order.getProduct().getId() + "|" + order.getQuantity());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Không thể ghi file.");
            return;
        }
        System.out.println("Lưu danh sách đơn hàng thành công.");
    }
    private static void readOrders() {
        try (BufferedReader reader = Files.newBufferedReader(Path.of(ORDER_FILE), StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (NoSuchFileException e) {
            System.out.println("Không tìm thấy file " + ORDER_FILE + ".");
        } catch (IOException e) {
            System.out.println("Không đọc được file: " + e.getMessage());
        }
    }
    private static Customer inputCustomer() {
        String id = readText("Nhập ID khách hàng: ");
        String name = readText("Nhập tên khách hàng: ");
        String phone = readText("Nhập SĐT khách hàng: ");
        return new Customer(id, name, phone);
    }
    private static Product inputProduct() {
        System.out.println("=== Chọn loại sản phẩm ===");
        System.out.println("1. Product - Sản phẩm thông thường");
        System.out.println("2. Book - Sách");
        System.out.println("3. Cake - Bánh");
        int type = readInt("Chọn loại sản phẩm: ", "Loại sản phẩm");
        if (type < 1 || type > 3) {
            throw new IllegalArgumentException("Loại sản phẩm không hợp lệ.");
        }
        String id = readText("Nhập ID sản phẩm: ");
        String name = readText("Nhập tên sản phẩm: ");
        double price = readDouble("Nhập giá sản phẩm: ", "Giá sản phẩm");
        int stock = readInt("Nhập số lượng tồn kho: ", "Tồn kho");
        if (type == 2) {
            return new Book(id, name, price, stock, readText("Nhập tác giả: "));
        } else if (type == 3) {
            return new Cake(id, name, price, stock, readText("Nhập thương hiệu: "));
        }
        return new GeneralProduct(id, name, price, stock);
    }
    private static String readText(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
    private static int readInt(String prompt, String fieldName) {
        System.out.print(prompt);
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(fieldName + " phải là số nguyên.");
        }
    }
    private static double readDouble(String prompt, String fieldName) {
        System.out.print(prompt);
        try {
            return Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(fieldName + " phải là số.");
        }
    }
}
