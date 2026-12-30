package cuoiki;

import java.util.Date;
import java.util.Scanner;

public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {
    }

    public SachThamKhao(String maSach, Date ngayNhap, double donGia, int soLuong, int namXuatBan,
            String nhaXuatBan, double thue) {
        super(maSach, ngayNhap, donGia, soLuong, namXuatBan, nhaXuatBan);
        setThue(thue);
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) {
        if (thue < 0) {
            throw new IllegalArgumentException("Thue khong duoc am!");
        }
        this.thue = thue;
    }

    @Override
    public double tinhThanhTien() {
        return (getSoLuong() * getDonGia()) + this.thue;
    }

    @Override
    public void Nhap(Scanner sc) {
        super.Nhap(sc);
        System.out.print("Nhap thue: ");
        try {
            setThue(Double.parseDouble(sc.nextLine().trim()));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Thue phai la so!");
        }
    }

    @Override
    public String toFileString() {
        return "STK;" + getMaSach() + ";" + formatNgayNhap() + ";" + getDonGia()
                + ";" + getSoLuong() + ";" + getNamXuatBan() + ";" + getNhaXuatBan()
                + ";" + thue;
    }

    @Override
    public String toString() {
        return "[STK] " + super.toString()
                + " | Thue: " + thue
                + " | Thanh tien: " + tinhThanhTien();
    }
}
