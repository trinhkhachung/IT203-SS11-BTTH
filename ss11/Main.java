package ss11;

import java.util.Scanner;

interface IMixable {
    void mix();
}

abstract class Drink {
    protected String id;
    protected String name;
    protected double price;

    public Drink(String id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public abstract double calculatePrice();

    public void displayInfo() {
        System.out.println("Mã: " + id);
        System.out.println("Tên: " + name);
        System.out.println("Giá gốc: " + price);
    }
}

class Coffee extends Drink {
    private boolean hasMilk;

    public Coffee(String id, String name, double price, boolean hasMilk) {
        super(id, name, price);
        this.hasMilk = hasMilk;
    }

    @Override
    public double calculatePrice() {
        if (hasMilk) {
            return price + 5000;
        }
        return price;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        if (hasMilk) {
            System.out.println("Loại: Có sữa");
        } else {
            System.out.println("Loại: Đen đá");
        }
    }
}

class FruitJuice extends Drink implements IMixable {
    private int discountPercent;

    public FruitJuice(String id, String name, double price, int discountPercent) {
        super(id, name, price);
        this.discountPercent = discountPercent;
    }

    @Override
    public double calculatePrice() {
        return price - (price * discountPercent / 100.0);
    }

    @Override
    public void mix() {
        System.out.println("Đang ép trái cây tươi...");
    }
}

public class Main {

    static Drink[] drinks = new Drink[100];
    static int count = 0;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            showMenu();
            System.out.print("Chọn chức năng: ");
            choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {

                case 1:
                    if (count == 0) {
                        System.out.println("Danh sách rỗng!");
                    } else {
                        for (int i = 0; i < count; i++) {
                            System.out.println("----- ĐỒ UỐNG " + i + " -----");
                            drinks[i].displayInfo();
                            System.out.println("Thành tiền: " + drinks[i].calculatePrice());

                            if (drinks[i] instanceof IMixable) {
                                ((IMixable) drinks[i]).mix();
                            }
                            System.out.println();
                        }
                    }
                    break;

                case 2:
                    if (count >= drinks.length) {
                        System.out.println("Danh sách đã đầy!");
                        break;
                    }
                    System.out.print("Nhập mã: ");
                    String idC = scanner.nextLine();
                    System.out.print("Nhập tên: ");
                    String nameC = scanner.nextLine();
                    System.out.print("Nhập giá: ");
                    double priceC = Double.parseDouble(scanner.nextLine());
                    System.out.print("Có sữa không? (true/false): ");
                    boolean hasMilk = Boolean.parseBoolean(scanner.nextLine());

                    drinks[count++] = new Coffee(idC, nameC, priceC, hasMilk);
                    System.out.println("Thêm Coffee thành công!");
                    break;

                case 3:
                    if (count >= drinks.length) {
                        System.out.println("Danh sách đã đầy!");
                        break;
                    }
                    System.out.print("Nhập mã: ");
                    String idF = scanner.nextLine();
                    System.out.print("Nhập tên: ");
                    String nameF = scanner.nextLine();
                    System.out.print("Nhập giá: ");
                    double priceF = Double.parseDouble(scanner.nextLine());
                    System.out.print("Nhập % giảm giá: ");
                    int discount = Integer.parseInt(scanner.nextLine());

                    drinks[count++] = new FruitJuice(idF, nameF, priceF, discount);
                    System.out.println("Thêm FruitJuice thành công!");
                    break;

                case 4:
                    System.out.print("Nhập index cần xóa: ");
                    int indexDelete = Integer.parseInt(scanner.nextLine());

                    if (indexDelete < 0 || indexDelete >= count) {
                        System.out.println("Index không hợp lệ!");
                    } else {
                        for (int i = indexDelete; i < count - 1; i++) {
                            drinks[i] = drinks[i + 1];
                        }
                        drinks[--count] = null;
                        System.out.println("Xóa thành công!");
                    }
                    break;

                case 0:
                    System.out.println("Thoát chương trình!");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }

        } while (choice != 0);

        scanner.close();
    }

    static void showMenu() {
        System.out.println("\n===== QUẢN LÝ COFFEE SHOP =====");
        System.out.println("1. Hiển thị danh sách");
        System.out.println("2. Thêm Coffee");
        System.out.println("3. Thêm FruitJuice");
        System.out.println("4. Xóa đồ uống");
        System.out.println("0. Thoát");
    }
}