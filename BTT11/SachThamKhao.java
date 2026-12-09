package BTT11;

import java.util.Date;
import java.util.Scanner;

public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {
    }

    public SachThamKhao(String maSach, Date ngayNhap, double donGia, int soLuong, String nhaXuatBan, double thue) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.thue = thue;
    }

    @Override
    public double tinhThanhTien() {
        return (this.soLuong * this.donGia) + this.thue;
    }

    @Override
    public void Nhap(Scanner sc) {
        super.Nhap(sc);
        System.out.print("Nhap thue: ");
        this.thue = Double.parseDouble(sc.nextLine());
    }

    @Override
    public void Xuat() {
        super.Xuat();
        System.out.println("Thue: " + this.thue);
        System.out.println("Thanh tien: " + tinhThanhTien());
    }
}
