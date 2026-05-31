import exception.InvalidPriceException;
import exception.OrderNotFoundException;
import exception.ProductNotFoundException;
import model.Order;
import model.Product;

import java.util.*;

public class Main {

    private static List<Product> productList = new ArrayList<>();
    private static Map<String, Order> orderMap = new HashMap<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean isRunning = true;

        productList.add(new Product(1, "Laptop Dell", 15000000));
        productList.add(new Product(2, "Chuột Logitech", 500000));

        while (isRunning) {
            System.out.println("\n================= MENU =================");
            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Xóa sản phẩm");
            System.out.println("3. Hiển thị sản phẩm");
            System.out.println("4. Tạo đơn hàng");
            System.out.println("5. Thêm sản phẩm vào đơn hàng");
            System.out.println("6. Hiển thị đơn hàng");
            System.out.println("0. Thoát");
            System.out.println("========================================");
            System.out.print("Lựa chọn của bạn: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    addProduct(scanner);
                    break;
                case "2":
                    deleteProduct(scanner);
                    break;
                case "3":
                    displayProducts();
                    break;
                case "4":
                    createOrder(scanner);
                    break;
                case "5":
                    addProductToOrder(scanner);
                    break;
                case "6":
                    displayOrderDetails(scanner);
                    break;
                case "0":
                    System.out.println("Thoát chương trình. Tạm biệt!");
                    isRunning = false;
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
        scanner.close();
    }

    // --- CHỨC NĂNG 1: Thêm sản phẩm (Có kiểm tra lỗi giá <= 0) ---
    private static void addProduct(Scanner scanner) {
        try {
            System.out.print("Nhập ID sản phẩm (số nguyên): ");
            int id = Integer.parseInt(scanner.nextLine());

            for (Product product : productList) {
                if (product.getId() == id) throw new Exception();
            }

            System.out.print("Nhập tên sản phẩm: ");
            String name = scanner.nextLine();

            System.out.print("Nhập giá sản phẩm: ");
            double price = Double.parseDouble(scanner.nextLine());

            if (price <= 0) {
                throw new InvalidPriceException("Lỗi: Giá sản phẩm phải lớn hơn 0!");
            }

            productList.add(new Product(id, name, price));
            System.out.println("Đã thêm sản phẩm thành công!");

        } catch (NumberFormatException e) {
            System.out.println("Lỗi định dạng: Vui lòng nhập đúng số (ID là số nguyên, Giá là số thực).");
        } catch (InvalidPriceException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("Id đã tồn tại! Hãy thử lại với id khác.");
        }
    }

    // --- CHỨC NĂNG 2: Xóa sản phẩm (Kiểm tra sản phẩm không tồn tại) ---
    private static void deleteProduct(Scanner scanner) {
        try {
            System.out.print("Nhập ID sản phẩm cần xóa: ");
            int id = Integer.parseInt(scanner.nextLine());

            Product foundProduct = null;
            for (Product p : productList) {
                if (p.getId() == id) {
                    foundProduct = p;
                    break;
                }
            }

            if (foundProduct == null) {
                throw new ProductNotFoundException("Lỗi: Không tìm thấy sản phẩm có ID = " + id);
            }

            productList.remove(foundProduct);
            System.out.println("Đã xóa sản phẩm thành công!");

        } catch (NumberFormatException e) {
            System.out.println("Lỗi định dạng: ID phải là số nguyên.");
        } catch (ProductNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    // --- CHỨC NĂNG 3: Hiển thị sản phẩm ---
    private static void displayProducts() {
        if (productList.isEmpty()) {
            System.out.println("Kho sản phẩm đang trống.");
            return;
        }
        System.out.println("\n--- DANH SÁCH SẢN PHẨM ---");
        for (Product p : productList) {
            System.out.println(p.toString());
        }
    }

    // --- CHỨC NĂNG 4: Tạo đơn hàng (Sử dụng Map) ---
    private static void createOrder(Scanner scanner) {
        System.out.print("Nhập mã đơn hàng mới (VD: ORD01): ");
        String orderId = scanner.nextLine().trim();

        if (orderMap.containsKey(orderId)) {
            System.out.println("Lỗi: Mã đơn hàng đã tồn tại!");
        } else {
            orderMap.put(orderId, new Order(orderId));
            System.out.println("Đã tạo đơn hàng thành công!");
        }
    }

    // --- CHỨC NĂNG 5: Thêm sản phẩm vào đơn hàng ---
    private static void addProductToOrder(Scanner scanner) {
        try {
            System.out.print("Nhập mã đơn hàng: ");
            String orderId = scanner.nextLine().trim();

            if (!orderMap.containsKey(orderId)) {
                throw new OrderNotFoundException("Lỗi: Không tìm thấy đơn hàng mã " + orderId);
            }

            System.out.print("Nhập ID sản phẩm muốn thêm: ");
            int productId = Integer.parseInt(scanner.nextLine());

            Product foundProduct = null;
            for (Product p : productList) {
                if (p.getId() == productId) {
                    foundProduct = p;
                    break;
                }
            }

            if (foundProduct == null) {
                throw new ProductNotFoundException("Lỗi: Không tìm thấy sản phẩm trong kho!");
            }

            orderMap.get(orderId).addProduct(foundProduct);
            System.out.println("Đã thêm sản phẩm vào đơn hàng!");

        } catch (NumberFormatException e) {
            System.out.println("Lỗi định dạng: ID sản phẩm phải là số nguyên.");
        } catch (OrderNotFoundException | ProductNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    // --- CHỨC NĂNG 6: Hiển thị đơn hàng ---
    private static void displayOrderDetails(Scanner scanner) {
        try {
            System.out.print("Nhập mã đơn hàng cần xem: ");
            String orderId = scanner.nextLine().trim();

            if (!orderMap.containsKey(orderId)) {
                throw new OrderNotFoundException("Lỗi: Không tìm thấy đơn hàng mã " + orderId);
            }

            // Gọi hàm in chi tiết của lớp Order
            orderMap.get(orderId).displayOrder();

        } catch (OrderNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
}
