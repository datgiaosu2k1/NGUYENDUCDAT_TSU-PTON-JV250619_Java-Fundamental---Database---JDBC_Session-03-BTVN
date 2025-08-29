import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap ten khach hang: ");
        String name = sc.nextLine();

        System.out.print("Nhap ten san pham: ");
        String productName = sc.nextLine();

        System.out.print("Gia san pham: ");
        double unitPrice = sc.nextDouble();

        System.out.print("So luong mua: ");
        int quantity = sc.nextInt();

        System.out.print("Khach co the thanh vien? (true/false): ");
        boolean isMember = sc.nextBoolean();

        // Kiểm tra đơn giản
        if (unitPrice < 0 || quantity <= 0) {
            System.out.println("Du lieu khong hop le (don gia >= 0, so luong > 0).");
            sc.close();
            return;
        }

        // Tính toán
        double subtotal = unitPrice * quantity;
        double discount = isMember ? 0.10 * subtotal : 0.0;     // 10% cho thanh vien
        double vatBase  = subtotal - discount;                  // VAT trên giá sau giam
        double vat      = 0.08 * vatBase;                       // 8%
        double total    = subtotal - discount + vat;

        // In hóa đơn
        System.out.println("\n=========== HOA DON SIEU THI ===========");
        System.out.printf("Khach hang  : %s%n", name);
        System.out.printf("San pham    : %s%n", productName);
        System.out.printf("So luong    : %d%n", quantity);
        System.out.printf("Don gia     : %,.2f%n", unitPrice);
        System.out.println("----------------------------------------");
        System.out.printf("Thanh tien  : %,.2f%n", subtotal);
        System.out.printf("Giam gia    : %,.2f%s%n", discount, isMember ? " (10%)" : "");
        System.out.printf("VAT (8%%)    : %,.2f%n", vat);
        System.out.println("----------------------------------------");
        System.out.printf("TONG THANH TOAN: %,.2f%n", total);
        System.out.println("=============== CAM ON ================");

        sc.close();
    }
}