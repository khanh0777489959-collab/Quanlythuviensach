package cuoiki;

import java.util.Date;
import java.util.Scanner;

public class SachGiaoKhoa extends Sach {
    private String tinhTrang;

    public SachGiaoKhoa() {
    }

    public SachGiaoKhoa(String maSach, Date ngayNhap, double donGia, int soLuong, int namXuatBan,
            String nhaXuatBan, String tinhTrang) {
        super(maSach, ngayNhap, donGia, soLuong, namXuatBan, nhaXuatBan);
        setTinhTrang(tinhTrang);
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) {
        if (tinhTrang == null) {
            throw new IllegalArgumentException("Tinh trang chi duoc nhap 'moi' hoac 'cu'!");
        }
        String tt = tinhTrang.trim().toLowerCase();
        if (tt.equals("moi") || tt.equals("mới")) {
            this.tinhTrang = "moi";
        } else if (tt.equals("cu") || tt.equals("cũ")) {
            this.tinhTrang = "cu";
        } else {
            throw new IllegalArgumentException("Tinh trang chi duoc nhap 'moi' hoac 'cu'!");
        }
    }

    @Override
    public double tinhThanhTien() {
        if (this.tinhTrang != null && this.tinhTrang.equalsIgnoreCase("moi")) {
            return getSoLuong() * getDonGia();
        }
        return getSoLuong() * getDonGia() * 0.5;
    }

    @Override
    public void Nhap(Scanner sc) {
        super.Nhap(sc);
        System.out.print("Nhap tinh trang (moi/cu): ");
        setTinhTrang(sc.nextLine());
    }

    @Override
    public String toFileString() {
        return "SGK;" + getMaSach() + ";" + formatNgayNhap() + ";" + getDonGia()
                + ";" + getSoLuong() + ";" + getNamXuatBan() + ";" + getNhaXuatBan()
                + ";" + tinhTrang;
    }

    @Override
    public String toString() {
        return "[SGK] " + super.toString()
                + " | Tinh trang: " + tinhTrang
                + " | Thanh tien: " + tinhThanhTien();
    }
}
