//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import exception.InvalidCreditsException;
import model.Subject;
import service.SubjectManager;

import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static SubjectManager<Subject> manager = new SubjectManager<>();

    // MENU
    public static void menu() {
        System.out.println("\n===== QUẢN LÝ MÔN HỌC =====");
        System.out.println("1. Hiển thị môn học");
        System.out.println("2. Thêm môn học");
        System.out.println("3. Xóa môn học");
        System.out.println("4. Tìm theo tên");
        System.out.println("5. Lọc theo tín chỉ");
        System.out.println("6. Thoát");
        System.out.print("Chọn: ");
    }

    public static void main(String[] args) {

        while (true) {
            menu();
            String choice = sc.nextLine();

            switch (choice) {

                // ================= DISPLAY =================
                case "1":
                    for (Subject s : manager.getAll()) {
                        System.out.println(s);
                    }
                    break;

                // ================= ADD =================
                case "2":
                    try {
                        System.out.print("Nhập code: ");
                        String code = sc.nextLine();

                        System.out.print("Nhập name: ");
                        String name = sc.nextLine();

                        System.out.print("Nhập credits: ");
                        int credits = Integer.parseInt(sc.nextLine());

                        InvalidCreditsException.validate(credits);

                        System.out.print("Nhập startDate (dd/MM/yyyy): ");
                        String date = sc.nextLine();

                        Subject s = new Subject(code, name, credits, date);
                        manager.addSubject(s);

                        System.out.println("Thêm môn học thành công!");

                    } catch (InvalidCreditsException e) {
                        System.out.println(e.getMessage());
                    } catch (Exception e) {
                        System.out.println("Lỗi nhập dữ liệu!");
                    }
                    break;

                // ================= DELETE =================
                case "3":
                    System.out.print("Nhập code cần xóa: ");
                    String code = sc.nextLine();

                    boolean removed = manager.removeSubject(code);

                    if (removed) {
                        System.out.println("Xóa thành công!");
                    } else {
                        System.out.println("Không tìm thấy môn học!");
                    }
                    break;

                // ================= SEARCH =================
                case "4":
                    System.out.print("Nhập tên cần tìm: ");
                    String name = sc.nextLine();

                    Subject result = manager.findByName(name);

                    if (result != null) {
                        System.out.println(result);
                    } else {
                        System.out.println("Không có môn học phù hợp");
                    }
                    break;

                // ================= FILTER =================
                case "5":
                    System.out.print("Nhập số tín chỉ tối thiểu: ");
                    int min = Integer.parseInt(sc.nextLine());

                    manager.filterByCredits(min);
                    break;

                // ================= EXIT =================
                case "6":
                    System.out.println("Thoát!");
                    return;

                default:
                    System.out.println("Sai chức năng!");
            }
        }
    }
}