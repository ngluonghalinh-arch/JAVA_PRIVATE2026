import java.util.ArrayList;
import java.util.List;

public class OrderServiceImpl implements OrderService {
    private List<Order> orders = new ArrayList<>();

    @Override
    public void addOrder(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("Đơn hàng không được để trống.");
        }
        if (indexOf(order.getId()) != -1) {
            throw new IllegalArgumentException("Đã tồn tại đơn hàng có ID " + order.getId() + ".");
        }
        orders.add(order);
    }

    @Override
    public void printOrders() {
        if (orders.isEmpty()) {
            System.out.println("Chưa có đơn hàng nào.");
            return;
        }
        for (Order order : orders) {
            System.out.println(order);
        }
    }

    @Override
    public void updateOrder(String id) {
        Order order = findOrder(id);
        String oldId = order.getId();
        HitShop.updateOrderDetails(order);
        if (!order.getId().equals(oldId) && countById(order.getId()) > 1) {
            String duplicatedId = order.getId();
            order.setId(oldId);
            throw new IllegalArgumentException("Đã tồn tại đơn hàng có ID " + duplicatedId + ".");
        }
        System.out.println("Sửa đơn hàng thành công!");
    }

    @Override
    public void deleteOrder(String id) {
        Order order = findOrder(id);
        orders.remove(order);
        System.out.println("Xóa đơn hàng thành công!");
    }

    @Override
    public List<Order> getOrders() {
        return new ArrayList<>(orders);
    }

    private Order findOrder(String id) {
        int index = indexOf(id);
        if (index == -1) {
            throw new IllegalArgumentException("Không tìm thấy đơn hàng có ID " + id + ".");
        }
        return orders.get(index);
    }

    private int indexOf(String id) {
        for (int i = 0; i < orders.size(); i++) {
            if (orders.get(i).getId().equals(id)) {
                return i;
            }
        }
        return -1;
    }

    private int countById(String id) {
        int count = 0;
        for (Order order : orders) {
            if (order.getId().equals(id)) {
                count++;
            }
        }
        return count;
    }
}
