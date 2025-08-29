import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] scores = new double[100]; // mảng lưu tối đa 100 học viên
        int count = 0; // số học viên đã nhập

        while (true) {
            // Menu
            System.out.println("*************** MENU ***************");
            System.out.println("1. Nhập điểm học viên");
            System.out.println("2. Hiển thị thống kê");
            System.out.println("3. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    // Nhập điểm
                    while (true) {
                        System.out.print("Nhập điểm (-1 để kết thúc): ");
                        double d = sc.nextDouble();
                        if (d == -1) break;
                        if (d < 0 || d > 10) {
                            System.out.println("⚠ Điểm phải từ 0 đến 10!");
                            continue;
                        }
                        scores[count] = d;
                        count++;
                        // Xếp loại
                        if (d < 5) System.out.println("→ Yếu");
                        else if (d < 7) System.out.println("→ Trung bình");
                        else if (d < 8) System.out.println("→ Khá");
                        else if (d < 9) System.out.println("→ Giỏi");
                        else System.out.println("→ Xuất sắc");
                    }
                    break;

                case 2:
                    if (count == 0) {
                        System.out.println("Chưa có dữ liệu!");
                    } else {
                        double sum = 0, max = scores[0], min = scores[0];
                        for (int i = 0; i < count; i++) {
                            sum += scores[i];
                            if (scores[i] > max) max = scores[i];
                            if (scores[i] < min) min = scores[i];
                        }
                        System.out.println("Số học viên: " + count);
                        System.out.println("Điểm trung bình: " + (sum / count));
                        System.out.println("Điểm cao nhất: " + max);
                        System.out.println("Điểm thấp nhất: " + min);
                    }
                    break;

                case 3:
                    System.out.println("Kết thúc chương trình!");
                    sc.close();
                    return; // thoát chương trình

                default:
                    System.out.println("⚠ Lựa chọn không hợp lệ!");
            }
            System.out.println();
        }
    }
}