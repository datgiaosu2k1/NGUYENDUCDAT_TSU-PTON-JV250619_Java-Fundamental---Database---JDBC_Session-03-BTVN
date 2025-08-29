import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int count = 0;
        long salarMax = 0;
        long salarMIn = 500000000;
        long sumSalar = 0;
        long sum0_5 = 0;
        long sum5_15 = 0;
        long sum15_50 = 0;
        long sum50plus = 0;


        while (true) {
            System.out.println("*************** MENU NHẬP BẢNG LƯƠNG ***************");
            System.out.println("1. nhập lương nhân viên");
            System.out.println("2. hiển thị thống kê");
            System.out.println("3. tính tổng số tiền thưởng cho nhân viên ");
            System.out.println("4. thoát");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Nhập lương nhân viên ");
                    long salarValue = sc.nextLong();
                    if (salarValue == -1) {
                        break;
                    } else if (salarValue > 0 && salarValue <= 500000000) {
                        // thực hiện xếp loại trong vòng lặp nhỏ
                        if (salarValue < 5000000) {
                            System.out.println("thu nhập thấp");
                            sum0_5 += salarValue;
                        } else if (salarValue < 15000000) {
                            System.out.println("thu nhập trung bình");
                            sum5_15 += salarValue;
                        } else if (salarValue < 50000000) {
                            System.out.println("thu nhập khá");
                            sum15_50 += salarValue;
                        } else {
                            System.out.println("thu nhập cao");
                            sum50plus += salarValue;
                        }
                        // tính tổng nhân viên,  lương cao nhất, lương thấp nhất
                        count++;
                        sumSalar += salarValue;

                        if (salarMIn > salarValue) {
                            salarMIn = salarValue;
                        }
                        if (salarMax < salarValue) {
                            salarMax = salarValue;
                        }


                    } else {
                        System.err.println("vui lòng nhập lương nhân viên trong khoảng từ 0-500tr!!!");
                    }
                    break;
                case 2:
                    if (count == 0) {
                        System.out.println("dữ liệu chưa được thêm vào");
                    } else {
                        System.out.println("số nhân viên đã nhập: " + count);
                        long avg = sumSalar / count;
                        System.out.println(" lương trung bình của nhân viên là: " + avg);
                        System.out.println("lương cao nhất là: " + salarMax);
                        System.out.println("lương thấp nhất là: " + salarMIn);
                        System.out.println("tổng lương là:" + sumSalar);


                    }
                    break;
                case 3:
                    if (count == 0) {
                        System.err.println("không có dữ liệu nhân viên");
                    }else{
                        double  totalBonus = sum0_5 * 0.05 +
                                sum5_15 * 0.1 +
                                sum15_50 * 0.15 +
                                sum50plus * 0.2;

                    System.out.println("tổng thưởng nhân viên là: "+ totalBonus);
                    }
                    // tính tổng thưởng nhân viên1
                    

                    break;
                case 4:
                    System.out.println("kết thúc chương trình nhập");
                    System.exit(0);
                    break;

                default:
                    System.err.println("nhập sai giá trị nhập, vui lòng nhập lại");
                    break;


            }

        }


    }
}
