import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.print("""
                    1. Thêm sản phẩm mới
                    2. Hiển thị danh sách sản phẩm
                    3. Cập nhật số lượng theo ID
                    4. Xóa sản phẩm đã hết hàng
                    5. Thoát chương trìrình
                    """);
            System.out.print("Lựa chọn của bạn: ");
            choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    addProduct(sc);
                    break;
                case 2:
                    display();
                    break;
                case 3:
                    updateQuantity(sc);
                    break;
                case 4:
                    deleteProduct();
                    break;
                case 5:
                    break;
            }
        } while (choice != 5);
    }

    public static void addProduct(Scanner sc) {
        System.out.print("Mời bạn nhập ID sản phẩm: ");
        int id = Integer.parseInt(sc.nextLine());
        System.out.print("Mời bạn nhập tên sản phẩm: ");
        String name = sc.nextLine();
        System.out.print("Mời bạn nhập giá sản phẩm: ");
        double price = Double.parseDouble(sc.nextLine());
        System.out.print("Mời bạn nhập số lượng sản phẩm: ");
        int quantity = Integer.parseInt(sc.nextLine());
        System.out.print("Mời bạn nhập danh mục sản phẩm: ");
        String category = sc.nextLine();
        for (Product product : Product.productList) {
            if (product.getId() == id) {
                throw new InvalidProductException("ID đã tồn tại");
            }
        }
        Product newProduct = new Product(id, name, price, quantity, category);
        Product.productList.add(newProduct);

    }

    public static void display() {
        for (Product product : Product.productList) {
            System.out.printf("ID: %d - Name: %s - Price: %.1f - Quantity: %d - Category: %s\n", product.getId(), product.getName(), product.getPrice(), product.getQuantity(), product.getCategory());
        }
    }

    public static void updateQuantity(Scanner sc) {
        System.out.println("Mời bạn nhập ID sản phẩm cần cập nhật: ");
        int id = Integer.parseInt(sc.nextLine());
        System.out.println("Nhập số lượng sản phẩm mới: ");
        int quantity = Integer.parseInt(sc.nextLine());

        for (Product product : Product.productList) {
            if (product.getId() == id) {
                product.setQuantity(quantity);
                return;
            }
        }
        throw new InvalidProductException("Không tìm thấy sản phẩm có ID: " + id);
    }

    public static void deleteProduct() {
        Product.productList = Product.productList.stream().filter(product -> product.getQuantity() > 0).toList();
    }
}