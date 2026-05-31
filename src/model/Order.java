package model;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private String orderId;
    private List<Product> products;

    public Order(String orderId) {
        this.orderId = orderId;
        this.products = new ArrayList<>();
    }

    public String getOrderId() { return orderId; }

    public void addProduct(Product product) {
        products.add(product);
    }

    public double calculateTotal() {
        double total = 0;
        for (Product p : products) {
            total += p.getPrice();
        }
        return total;
    }

    public void displayOrder() {
        System.out.println("--- CHI TIẾT ĐƠN HÀNG: " + orderId + " ---");
        if (products.isEmpty()) {
            System.out.println("Đơn hàng chưa có sản phẩm nào.");
        } else {
            for (Product p : products) {
                System.out.println(" - " + p.getName() + " (Giá: " + p.getPrice() + ")");
            }
            System.out.printf("=> TỔNG TIỀN: %,.0f VNĐ\n", calculateTotal());
        }
    }
}
