import java.util.Scanner;

public class EmployeeManagement {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int count = 0;
        double tongLuong = 0;
        double max = Double.MIN_VALUE;
        double min = Double.MAX_VALUE;
        double[] salaries = new double[1000];
        while (true){
            System.out.println("**************** MENU NHẬP LƯƠNG ***************");
            System.out.println("1. Nhập lương nhân viên");
            System.out.println("2. Hiện thị thống kê");
            System.out.println("3. Tính tổng số tiền thưởng cho nhân viên");
            System.out.println("4. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice){
                case 1:
                    while (true){
                        System.out.print("Nhập lương ( -1 để dừng): ");
                        double luong = Double.parseDouble(sc.nextLine());
                        if (luong == -1) break;
                        if (luong < 0 || luong > 500000000) {
                            System.out.println("Lương không hợp lệ!");
                            continue;
                        }
                        if (luong < 5000000) {
                            System.out.println("Thu nhập thấp");
                        } else if (luong < 15000000) {
                            System.out.println("Thu nhập trung bình");
                        } else if (luong < 50000000) {
                            System.out.println("Thu nhập khá");
                        } else {
                            System.out.println("Thu nhập cao");
                        }
                        salaries[count] = luong;
                        count++;
                        tongLuong += luong;

                        if (luong > max) max = luong;
                        if (luong < min) min = luong;
                    }
                    break;
                case 2:
                    if (count == 0) {
                        System.out.println("Chưa có dữ liệu");
                    } else {
                        double avg = tongLuong / count;
                        System.out.println("Số nhân viên: " + count);
                        System.out.printf("Lương trung bình: %.0f VND\n", avg);
                        System.out.printf("Lương cao nhất: %.0f VND\n",max);
                        System.out.printf("Lương thấp nhất: %.0f VND\n", min);
                        System.out.printf("Tổng lương: %.0f VND\n", tongLuong);
                    }
                    break;
                case 3:
                    if (count == 0) {
                        System.out.println("Chưa có dữ liệu");
                    } else {
                        double tongThuong = 0;

                        for (int i = 0; i < count; i++) {
                            double luong = salaries[i];
                            double thuong = 0;

                            if (luong < 5000000) thuong = luong * 0.05;
                            else if (luong < 15000000) thuong = luong * 0.10;
                            else if (luong < 50000000) thuong = luong * 0.15;
                            else if (luong <= 100000000) thuong = luong * 0.20;
                            else thuong = luong * 0.25;

                            tongThuong += thuong;
                        }
                        System.out.println("------------ Tính tổng số tiền thưởng nhân viên ---------------");
                        System.out.printf("Tổng tiền thưởng: %.0f VND\n", tongThuong);
                    }
                case 4:
                    System.out.println("Kết thúc chương trình");
                    System.exit(0);

                default:
                    System.out.println("Lựa chọn không hợp lệ");
            }
        }
    }
}
