package Session11.Bai5;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DoctorDAO dao = new DoctorDAO();

        while (true) {
            System.out.println("\n HE THONG QUAN LY BENH VIEN RIKKEI-CARE");
            System.out.println("1. Xem danh sach bac si");
            System.out.println("2. Them bac si moi");
            System.out.println("3. Thong ke chuyen khoa");
            System.out.println("4. Thoat");
            System.out.print("Chon chuc nang: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    ArrayList<Doctor> list = dao.getAllDoctors();
                    if (list.isEmpty()) {
                        System.out.println("Khong co du lieu.");
                    } else {
                        System.out.println(" DANH SACH BAC SI");
                        for (Doctor d : list) {
                            System.out.println(
                                    d.getDoctorId() + " | " +
                                            d.getFullName() + " | " +
                                            d.getSpecialty() + " | " +
                                            d.getShiftDate()
                            );
                        }
                    }
                    break;

                case 2:
                    System.out.print("Nhap ma bac si: ");
                    String id = sc.nextLine();

                    if (id.trim().isEmpty()) {
                        System.out.println("Ma bac si khong duoc de trong.");
                        break;
                    }

                    if (dao.existsById(id)) {
                        System.out.println("Ma bac si da ton tai.");
                        break;
                    }

                    System.out.print("Nhap ho ten: ");
                    String name = sc.nextLine();

                    if (name.trim().isEmpty()) {
                        System.out.println("Ho ten khong duoc de trong.");
                        break;
                    }

                    System.out.print("Nhap chuyen khoa: ");
                    String specialty = sc.nextLine();

                    if (specialty.trim().isEmpty()) {
                        System.out.println("Chuyen khoa khong duoc de trong.");
                        break;
                    }

                    System.out.print("Nhap ngay thang (yyyy-MM-dd): ");
                    String shiftDate = sc.nextLine();

                    if (!shiftDate.matches("\\d{4}-\\d{2}-\\d{2}")) {
                        System.out.println("Sai dinh dang ngay. Dung yyyy-MM-dd");
                        break;
                    }

                    Doctor doctor = new Doctor(id, name, specialty, shiftDate);
                    if (dao.addDoctor(doctor)) {
                        System.out.println("Them bac si thanh cong.");
                    } else {
                        System.out.println("Them that bai.");
                    }
                    break;

                case 3:
                    dao.statisticBySpecialty();
                    break;

                case 4:
                    System.out.println("Thoat chuong trinh.");
                    return;

                default:
                    System.out.println("Lua chon khong hop le.");
            }
        }
    }
}