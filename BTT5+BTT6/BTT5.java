import java.util.ArrayList;
import java.util.Scanner;

public class BTT5 {
    static class Sach {
        private String maSach;
        private String tenSach;
        private String tacGia;
        private double donGia;
        private int soLuong;

        public Sach() {
        }

        public Sach(String maSach, String tenSach, String tacGia, double donGia, int soLuong) {
            this.maSach = maSach;
            this.tenSach = tenSach;
            this.tacGia = tacGia;
            this.donGia = donGia;
            this.soLuong = soLuong;
        }

        public int getSoLuong() {
            return soLuong;
        }

        public double tinhGiaTri() {
            return donGia * soLuong;
        }

        public boolean kiemTraMa(String ma) {
            return this.maSach != null && this.maSach.equalsIgnoreCase(ma);
        }

        public void Nhap(Scanner sc) {
            System.out.print("Nhap ma sach: ");
            this.maSach = sc.nextLine();
            System.out.print("Nhap ten sach: ");
            this.tenSach = sc.nextLine();
            System.out.print("Nhap tac gia: ");
            this.tacGia = sc.nextLine();
            System.out.print("Nhap don gia: ");
            this.donGia = Double.parseDouble(sc.nextLine());
            System.out.print("Nhap so luong: ");
            this.soLuong = Integer.parseInt(sc.nextLine());
        }

        public void Xuat() {
            System.out.println("Ma sach: " + maSach);
            System.out.println("Ten sach: " + tenSach);
            System.out.println("Tac gia: " + tacGia);
            System.out.println("Don gia: " + donGia);
            System.out.println("So luong: " + soLuong);
            System.out.println("Gia tri: " + tinhGiaTri());
        }
    }

    public static void nhapNSach(ArrayList<Sach> dsSach, Scanner sc) {
        System.out.print("Nhap so luong sach can them (n): ");
        int n = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < n; i++) {
            System.out.println("--- Nhap thong tin sach thu " + (i + 1) + " ---");
            Sach s = new Sach();
            s.Nhap(sc);
            dsSach.add(s);
        }
        System.out.println("Da nhap thanh cong " + n + " cuon sach!");
    }

    public static void xuatDanhSach(ArrayList<Sach> dsSach) {
        if (dsSach.isEmpty()) {
            System.out.println("Danh sach sach dang rong!");
            return;
        }
        System.out.println("\n=== DANH SACH SACH ===");
        for (int i = 0; i < dsSach.size(); i++) {
            System.out.println("--- Sach thu " + (i + 1) + " ---");
            dsSach.get(i).Xuat();
        }
    }

    public static void tinhTong(ArrayList<Sach> dsSach) {
        int tongSoLuong = 0;
        double tongGiaTri = 0;
        for (Sach s : dsSach) {
            tongSoLuong += s.getSoLuong();
            tongGiaTri += s.tinhGiaTri();
        }
        System.out.println("Tong so luong sach: " + tongSoLuong);
        System.out.println("Tong gia tri sach: " + tongGiaTri);
    }

    public static void timSachTheoMa(ArrayList<Sach> dsSach, Scanner sc) {
        System.out.print("Nhap ma sach can tim: ");
        String ma = sc.nextLine();
        boolean timThay = false;
        for (Sach s : dsSach) {
            if (s.kiemTraMa(ma)) {
                System.out.println("=== TIM THAY SACH ===");
                s.Xuat();
                timThay = true;
                break;
            }
        }
        if (!timThay) {
            System.out.println("Khong tim thay sach co ma: " + ma);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Sach> dsSach = new ArrayList<>();
        int chon;

        do {
            System.out.println("\n=== MENU QUAN LY SACH (BTT5) ===");
            System.out.println("1. Nhap n sach");
            System.out.println("2. Hien thi danh sach sach");
            System.out.println("3. Tinh tong so luong va tong gia tri sach");
            System.out.println("4. Tim sach theo ma");
            System.out.println("0. Thoat");
            System.out.print("Chon chuc nang: ");
            chon = Integer.parseInt(sc.nextLine());

            switch (chon) {
                case 1:
                    nhapNSach(dsSach, sc);
                    break;
                case 2:
                    xuatDanhSach(dsSach);
                    break;
                case 3:
                    tinhTong(dsSach);
                    break;
                case 4:
                    timSachTheoMa(dsSach, sc);
                    break;
                case 0:
                    System.out.println("Da thoat chuong trinh!");
                    break;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        } while (chon != 0);

        sc.close();
    }
}
