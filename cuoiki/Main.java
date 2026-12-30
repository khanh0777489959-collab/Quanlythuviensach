package cuoiki;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Main {
    private static final String TEN_FILE = "SACH.TXT";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DSSach ds = new DSSach(sc);
        SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");
        df.setLenient(false);

        while (true) {
            System.out.println("\n===== QUAN LY THU VIEN SACH =====");
            System.out.println("1. Them moi sach");
            System.out.println("2. Xoa sach");
            System.out.println("3. Cap nhat sach");
            System.out.println("4. Tim kiem sach theo ma");
            System.out.println("5. Xuat danh sach sach");
            System.out.println("6. Thong ke tong tien theo loai va tat ca");
            System.out.println("7. Tinh trung binh don gia sach tham khao");
            System.out.println("8. Xuat sach giao khoa theo nha xuat ban");
            System.out.println("9. Ghi danh sach ra file " + TEN_FILE);
            System.out.println("10. Doc danh sach tu file " + TEN_FILE);
            System.out.println("0. Thoat");
            System.out.print("Chon chuc nang: ");

            int chon;
            try {
                chon = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Loi: Vui long nhap so hop le!");
                continue;
            }

            switch (chon) {
                case 1:
                    try {
                        System.out.println("1. Them Sach Giao Khoa (truyen tham so)");
                        System.out.println("2. Them Sach Tham Khao (truyen tham so)");
                        System.out.println("3. Them nhanh bang phuong thuc Nhap()");
                        System.out.print("Chon cach them: ");
                        int cach = Integer.parseInt(sc.nextLine().trim());

                        if (cach == 3) {
                            ds.themMoi();
                        } else if (cach == 1 || cach == 2) {
                            System.out.print("Nhap ma sach: ");
                            String maSach = sc.nextLine();

                            System.out.print("Nhap ngay nhap (dd/MM/yyyy): ");
                            Date ngayNhap = df.parse(sc.nextLine().trim());

                            System.out.print("Nhap don gia: ");
                            double donGia = Double.parseDouble(sc.nextLine().trim());

                            System.out.print("Nhap so luong: ");
                            int soLuong = Integer.parseInt(sc.nextLine().trim());

                            System.out.print("Nhap nam xuat ban: ");
                            int namXuatBan = Integer.parseInt(sc.nextLine().trim());

                            System.out.print("Nhap nha xuat ban: ");
                            String nhaXuatBan = sc.nextLine();

                            if (cach == 1) {
                                System.out.print("Nhap tinh trang (moi/cu): ");
                                String tinhTrang = sc.nextLine();
                                ds.themSach(maSach, ngayNhap, donGia, soLuong, namXuatBan, nhaXuatBan, tinhTrang);
                            } else {
                                System.out.print("Nhap thue: ");
                                double thue = Double.parseDouble(sc.nextLine().trim());
                                ds.themSach(maSach, ngayNhap, donGia, soLuong, namXuatBan, nhaXuatBan, thue);
                            }
                            System.out.println("Da them sach thanh cong!");
                        } else {
                            System.out.println("Lua chon khong hop le!");
                        }
                    } catch (ParseException e) {
                        System.out.println("Loi: Ngay nhap phai dung dinh dang dd/MM/yyyy!");
                    } catch (NumberFormatException e) {
                        System.out.println("Loi: Du lieu so khong hop le!");
                    } catch (Exception e) {
                        System.out.println("Loi: " + e.getMessage());
                    }
                    break;
                case 2:
                    ds.xoa();
                    break;
                case 3:
                    ds.capNhat();
                    break;
                case 4:
                    ds.timKiem();
                    break;
                case 5:
                    ds.xuatDanhSach();
                    break;
                case 6:
                    ds.thongKeTheoLoai();
                    break;
                case 7:
                    try {
                        System.out.println("Trung binh don gia sach tham khao: " + ds.tinhTrungBinhDonGiaSTK());
                    } catch (Exception e) {
                        System.out.println("Loi: " + e.getMessage());
                    }
                    break;
                case 8:
                    ds.xuatSGKTheoNXB();
                    break;
                case 9:
                    try {
                        ds.ghiFile(TEN_FILE);
                        System.out.println("Da ghi danh sach vao file " + TEN_FILE + " thanh cong!");
                    } catch (Exception e) {
                        System.out.println("Loi ghi file: " + e.getMessage());
                    }
                    break;
                case 10:
                    try {
                        ds.docFile(TEN_FILE);
                    } catch (Exception e) {
                        System.out.println("Loi doc file: " + e.getMessage());
                    }
                    break;
                case 0:
                    System.out.println("Da thoat chuong trinh!");
                    sc.close();
                    return;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        }
    }
}
