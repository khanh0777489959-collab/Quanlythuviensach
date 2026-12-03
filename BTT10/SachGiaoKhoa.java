package BTT10;

import java.util.Date;
import java.util.Scanner;

public class SachGiaoKhoa extends Sach {
    private String tinhTrang;

    public SachGiaoKhoa() {
    }

    public SachGiaoKhoa(String maSach, Date ngayNhap, double donGia, int soLuong, String nhaXuatBan, String tinhTrang) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.tinhTrang = tinhTrang;
    }

    @Override
    public double tinhThanhTien() {
        if (this.tinhTrang != null && this.tinhTrang.equalsIgnoreCase("moi")) {
            return this.soLuong * this.donGia;
        }
        return this.soLuong * this.donGia * 0.5;
    }

    @Override
    public void Nhap(Scanner sc) {
        super.Nhap(sc);
        System.out.print("Nhap tinh trang (moi/cu): ");
        this.tinhTrang = sc.nextLine();
    }

    @Override
    public void Xuat() {
        super.Xuat();
        System.out.println("Tinh trang: " + this.tinhTrang);
        System.out.println("Thanh tien: " + tinhThanhTien());
    }
}
