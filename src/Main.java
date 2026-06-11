import java.util.Scanner;

public class Main {
    static OrderManager manager = new OrderManager();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        do {
            menu();
            System.out.print("Lựa chọn của bạn: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    addOrder();
                    break;
                case 2:
                    updateOrder();
                    break;
                case 3:
                    deleteOrder();
                    break;
                case 4:
                    manager.display();
                    break;
                case 5:
                    System.exit(0);
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (true);
    }

    public static void menu() {
        System.out.println("*************** MENU QUẢN LÝ ĐƠN HÀNG ***************");
        System.out.println("1. Thêm đơn hàng");
        System.out.println("2. Sửa đơn hàng");
        System.out.println("3. Xóa đơn hàng");
        System.out.println("4. Hiển thị danh sách đơn hàng");
        System.out.println("5. Thoát");
    }

    // Thêm đơn hàng
    public static void addOrder() {
        String id;

        do {
            System.out.print("Nhập mã đơn hàng: ");
            id = sc.nextLine();

            if (id.trim().isEmpty()) {
                System.out.println("Vui lòng không để trống!");
            }
        } while (id.trim().isEmpty());

        System.out.print("Nhập tên khách hàng: ");
        String name = sc.nextLine();

        manager.add(new Order(id, name));

        System.out.println("Đơn hàng đã được thêm thành công.");
    }

    // Sửa đơn hàng
    public static void updateOrder() {
        manager.display();

        System.out.print("Nhập mã đơn hàng cần sửa: ");
        String id = sc.nextLine();

        int index = manager.findIndexById(id);

        if (index == -1) {
            System.out.println("Không tìm thấy đơn hàng!");
            return;
        }

        System.out.print("Nhập tên khách hàng mới: ");
        String newName = sc.nextLine();

        manager.update(index, new Order(id, newName));

        System.out.println("Đơn hàng đã được sửa thành công.");
    }

    // Xóa đơn hàng
    public static void deleteOrder() {
        manager.display();

        System.out.print("Nhập mã đơn hàng cần xóa: ");
        String id = sc.nextLine();

        int index = manager.findIndexById(id);

        if (index == -1) {
            System.out.println("Không tìm thấy đơn hàng!");
            return;
        }

        manager.delete(index);

        System.out.println("Đơn hàng đã được xóa thành công.");
    }
}