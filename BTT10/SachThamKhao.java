package BTT10;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class SachThamKhao implements IThanhtien {
    private String maSach;
    private Date ngayNhap;
    private double donGia;
    private int soLuong;
    private String nhaXuatBan;
    private double thue;
    private double thanhTien;

    public SachThamKhao() {
    }

    public SachThamKhao(String maSach, Date ngayNhap, double donGia, int soLuong, String nhaXuatBan, double thue) {
        this.maSach = maSach;
        this.ngayNhap = ngayNhap;
        this.donGia = donGia;
        this.soLuong = soLuong;
        this.nhaXuatBan = nhaXuatBan;
        this.thue = thue;
        tinhThanhTien();
    }

    @Override
    public void tinhThanhTien() {
        this.thanhTien = (this.soLuong * this.donGia) + this.thue;
    }

    public boolean kiemTraMa(String ma) {
        return this.maSach != null && this.maSach.equalsIgnoreCase(ma);
    }

    public void Nhap(Scanner sc) {
        System.out.print("Nhap ma sach: ");
        this.maSach = sc.nextLine();
        try {
            SimpleDateFormat d = new SimpleDateFormat("dd/MM/yyyy");
            System.out.print("Nhap ngay nhap (dd/MM/yyyy): ");
            this.ngayNhap = d.parse(sc.nextLine());
        } catch (Exception e) {
            this.ngayNhap = new Date();
        }
        System.out.print("Nhap don gia: ");
        this.donGia = Double.parseDouble(sc.nextLine());
        System.out.print("Nhap so luong: ");
        this.soLuong = Integer.parseInt(sc.nextLine());
        System.out.print("Nhap nha xuat ban: ");
        this.nhaXuatBan = sc.nextLine();
        System.out.print("Nhap thue: ");
        this.thue = Double.parseDouble(sc.nextLine());
        tinhThanhTien();
    }

    public void Xuat() {
        SimpleDateFormat d = new SimpleDateFormat("dd/MM/yyyy");
        String strNgay = (this.ngayNhap != null) ? d.format(this.ngayNhap) : "N/A";
        System.out.println("Ma sach: " + this.maSach);
        System.out.println("Ngay nhap: " + strNgay);
        System.out.println("Don gia: " + this.donGia);
        System.out.println("So luong: " + this.soLuong);
        System.out.println("Nha xuat ban: " + this.nhaXuatBan);
        System.out.println("Thue: " + this.thue);
        System.out.println("Thanh tien: " + this.thanhTien);
    }
}
