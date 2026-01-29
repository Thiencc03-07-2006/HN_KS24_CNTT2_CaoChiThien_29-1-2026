import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String[] studentIds = new String[100];
        Scanner sc = new Scanner(System.in);
        int choose;
        int n = 0;
        do {
            System.out.println("""
                    1.	Hiển thị
                    2.	Thêm mới (Có Regex)
                    3.	Cập nhật
                    4.	Xóa một MSSV cụ thể
                    5.	Tìm kiếm (Regex)
                    """);
            System.out.print("Mời nhập lựa chọn: ");
            choose = sc.nextInt();
            sc.nextLine();
            switch (choose) {
                case 1:
                    if (n == 0) {
                        System.out.println("Danh sách trống");
                        break;
                    }
                    //Hiện thị danh sách
                    System.out.println("Danh sách MSSV hiện có");
                    System.out.println("STT | MSSV");
                    for (int i = 0; i < n; i++) {
                        System.out.printf("%-3d | %s\n", i + 1, studentIds[i]);
                    }
                    break;
                case 2:
                    if (n == 100) {
                        System.out.println("Danh sách đầy");
                        break;
                    }
                    String id;
                    while (true) {
                        System.out.print("Nhập MSSV mới: ");
                        id = sc.nextLine().trim();
                        //Kiểm tra regex
                        if (id.matches("^B\\d{7}$")) {
                            System.out.println("MSSV hợp lệ: " + id);
                            studentIds[n] = id;
                            n++;
                            break;
                        } else {
                            System.out.println("MSSV không hợp lệ!");
                            System.out.println("MSSV phải bắt đầu bằng chữ B, theo sau là đúng 7 chữ số (Ví dụ: B2101234)");
                        }
                    }
                    break;
                case 3:
                    System.out.print("Nhập vị trí (index) cần sửa");
                    int index = sc.nextInt();
                    sc.nextLine();
                    if (index >= n || index < 0) {
                        System.out.println("Vị trí không hợp lệ");
                        break;
                    }
                    String temp;
                    while (true) {
                        System.out.print("Nhập MSSV mới: ");
                        temp = sc.nextLine().trim();
                        //Kiểm tra regex
                        if (temp.matches("^B\\d{7}$")) {
                            System.out.println("MSSV hợp lệ: " + temp);
                            studentIds[index] = temp;
                            break;
                        } else {
                            System.out.println("MSSV không hợp lệ!");
                            System.out.println("MSSV phải bắt đầu bằng chữ B, theo sau là đúng 7 chữ số (Ví dụ: B2101234)");
                        }
                    }
                    break;
                case 4:
                    if (n == 0) {
                        System.out.println("Danh sách trống");
                        break;
                    }
                    System.out.print("Nhập MSSV cần xóa: ");
                    String deleteId = sc.nextLine().trim();
                    int indexDelete = -1;
                    // Tìm index;
                    for (int i = 0; i < n; i++) {
                        if (studentIds[i].equals(deleteId)) {
                            indexDelete = i;
                            break;
                        }
                    }
                    if (indexDelete == -1) {
                        System.out.println("Không tìm thấy MSSV cần xóa!");
                    } else {
                        // Dồn mảng sang trái
                        for (int i = indexDelete; i < n - 1; i++) {
                            studentIds[i] = studentIds[i + 1];
                        }
                        n--;
                        System.out.println("Xóa MSSV thành công!");
                    }
                    break;
                case 5:
                    if (n == 0) {
                        System.out.println("Danh sách trống");
                        break;
                    }
                    // Tim kiem MSSV
                    System.out.print("Mời bạn nhập chuỗi can tim: ");
                    String keyword = sc.nextLine().toLowerCase();
                    boolean found = false;
                    for (int i = 0; i < n; i++) {
                        if (studentIds[i].toLowerCase().contains(keyword)) {
                            System.out.println(studentIds[i]);
                            found = true;
                        }
                    }
                    if (!found) {
                        System.out.println("Khong tim thay MSSV phu hop!");
                    }
                    break;
                case 6:
                    System.out.println("Thoát trường trình");
                    break;
                default:
            }
        } while (choose != 6);
    }
}