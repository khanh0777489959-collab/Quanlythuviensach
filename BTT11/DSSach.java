package BTT11;

import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

public class DSSach {
    private ArrayList<Sach> dsSach = new ArrayList<>();
    private Scanner sc;

    public DSSach() {
        this(new Scanner(System.in));
    }

    public DSSach(Scanner sc) {
        this.sc = sc;
    }

    public void themSach(Sach s) {
        if (s != null) {
            dsSach.add(s);
        }
    }

    public void themSach(String maSach, Date ngayNhap, double donGia, int soLuong, String nhaXuatBan, double thue) {
        SachThamKhao stk = new SachThamKhao(maSach, ngayNhap, donGia, soLuong, nhaXuatBan, thue);
        dsSach.add(stk);
    }

    public void themSach(String maSach, Date ngayNhap, double donGia, int soLuong, String nhaXuatBan, String tinhTrangMoiCu) {
        SachGiaoKhoa sgk = new SachGiaoKhoa(maSach, ngayNhap, donGia, soLuong, nhaXuatBan, tinhTrangMoiCu);
        dsSach.add(sgk);
    }

    public void themMoi() {
        System.out.print("Chon loai sach (1: Sach Giao Khoa, 2: Sach Tham Khao): ");
        int loai = Integer.parseInt(sc.nextLine());
        Sach s;
        if (loai == 1) {
            s = new SachGiaoKhoa();
        } else {
            s = new SachThamKhao();
        }
        s.Nhap(sc);
        themSach(s);
        System.out.println("Da them sach thanh cong!");
    }

    public void xoa() {
        System.out.print("Nhap ma sach can xoa: ");
        String ma = sc.nextLine();
        for (int i = 0; i < dsSach.size(); i++) {
            if (dsSach.get(i).kiemTraMa(ma)) {
                dsSach.remove(i);
                System.out.println("Da xoa sach co ma: " + ma);
                return;
            }
        }
        System.out.println("Khong tim thay ma sach: " + ma);
    }

    public void capNhat() {
        System.out.print("Nhap ma sach can cap nhat: ");
        String ma = sc.nextLine();
        for (Sach s : dsSach) {
            if (s.kiemTraMa(ma)) {
                System.out.println("Nhap thong tin moi:");
                s.Nhap(sc);
                System.out.println("Cap nhat thanh cong!");
                return;
            }
        }
        System.out.println("Khong tim thay ma sach: " + ma);
    }

    public void xuatDanhSach() {
        System.out.println("DANH SACH SACH GIAO KHOA:");
        for (Sach s : dsSach) {
            if (s instanceof SachGiaoKhoa) {
                s.Xuat();
            }
        }
        System.out.println("DANH SACH SACH THAM KHAO:");
        for (Sach s : dsSach) {
            if (s instanceof SachThamKhao) {
                s.Xuat();
            }
        }
    }

    public void thongKeTheoLoai() {
        int demSGK = 0;
        double tongTienSGK = 0;
        int demSTK = 0;
        double tongTienSTK = 0;

        for (Sach s : dsSach) {
            if (s instanceof SachGiaoKhoa) {
                demSGK++;
                tongTienSGK += s.tinhThanhTien();
            } else if (s instanceof SachThamKhao) {
                demSTK++;
                tongTienSTK += s.tinhThanhTien();
            }
        }

        System.out.println("=== THONG KE THEO LOAI SACH ===");
        System.out.println("Sach Giao Khoa - So dau sach: " + demSGK + " | Tong thanh tien: " + tongTienSGK);
        System.out.println("Sach Tham Khao - So dau sach: " + demSTK + " | Tong thanh tien: " + tongTienSTK);
    }

    public double tinhTongTien() {
        double tongTien = 0;
        for (Sach s : dsSach) {
            tongTien += s.tinhThanhTien();
        }
        return tongTien;
    }
}