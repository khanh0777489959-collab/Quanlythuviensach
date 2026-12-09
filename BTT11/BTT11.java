package BTT11;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class BTT11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DSSach ds = new DSSach(sc);
        SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");

        while (true) {
            System.out.println("\n1. Them moi sach");
            System.out.println("2. Xoa sach");
            System.out.println("3. Cap nhat sach");
            System.out.println("4. Xuat danh sach");
            System.out.println("5. Thong ke theo loai sach");
            System.out.println("6. Tinh tong tien tat ca sach");
            System.out.println("0. Thoat");
            System.out.print("Chon chuc nang: ");
            int chon = Integer.parseInt(sc.nextLine());

            switch (chon) {
                case 1:
                    System.out.println("1. Them Sach Giao Khoa (thong tin co ban + tinh trang)");
                    System.out.println("2. Them Sach Tham Khao (thong tin co ban + thue)");
                    System.out.println("3. Them doi tuong Sach tao san");
                    System.out.print("Chon cach them: ");
                    int cach = Integer.parseInt(sc.nextLine());
                    if (cach == 3) {
                        ds.themMoi();
                    } else {
                        System.out.print("Nhap ma sach: ");
                        String maSach = sc.nextLine();
                        Date ngayNhap;
                        try {
                            System.out.print("Nhap ngay nhap (dd/MM/yyyy): ");
                            ngayNhap = df.parse(sc.nextLine());
                        } catch (Exception e) {
                            ngayNhap = new Date();
                        }
                        System.out.print("Nhap don gia: ");
                        double donGia = Double.parseDouble(sc.nextLine());
                        System.out.print("Nhap so luong: ");
                        int soLuong = Integer.parseInt(sc.nextLine());
                        System.out.print("Nhap nha xuat ban: ");
                        String nhaXuatBan = sc.nextLine();

                        if (cach == 1) {
                            System.out.print("Nhap tinh trang (moi/cu): ");
                            String tinhTrangMoiCu = sc.nextLine();
                            ds.themSach(maSach, ngayNhap, donGia, soLuong, nhaXuatBan, tinhTrangMoiCu);
                        } else {
                            System.out.print("Nhap thue: ");
                            double thue = Double.parseDouble(sc.nextLine());
                            ds.themSach(maSach, ngayNhap, donGia, soLuong, nhaXuatBan, thue);
                        }
                        System.out.println("Da them sach thanh cong!");
                    }
                    break;
                case 2:
                    ds.xoa();
                    break;
                case 3:
                    ds.capNhat();
                    break;
                case 4:
                    ds.xuatDanhSach();
                    break;
                case 5:
                    ds.thongKeTheoLoai();
                    break;
                case 6:
                    System.out.println("Tong tien tat ca sach trong thu vien: " + ds.tinhTongTien());
                    break;
                case 0:
                    sc.close();
                    return;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        }
    }
}