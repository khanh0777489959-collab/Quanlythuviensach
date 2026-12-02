package BTT10;

import java.util.ArrayList;
import java.util.Scanner;

public class DSSach {
    private ArrayList<SachGiaoKhoa> dsSGK = new ArrayList<>();
    private ArrayList<SachThamKhao> dsSTK = new ArrayList<>();
    private Scanner sc;

    public DSSach() {
        this(new Scanner(System.in));
    }

    public DSSach(Scanner sc) {
        this.sc = sc;
    }

    public void themMoi() {
        System.out.print("Chon loai sach (1: Sach Giao Khoa, 2: Sach Tham Khao): ");
        int loai = Integer.parseInt(sc.nextLine());
        if (loai == 1) {
            SachGiaoKhoa sgk = new SachGiaoKhoa();
            sgk.Nhap(sc);
            dsSGK.add(sgk);
        } else {
            SachThamKhao stk = new SachThamKhao();
            stk.Nhap(sc);
            dsSTK.add(stk);
        }
        System.out.println("Da them sach thanh cong!");
    }

    public void xoa() {
        System.out.print("Nhap ma sach can xoa: ");
        String ma = sc.nextLine();
        for (int i = 0; i < dsSGK.size(); i++) {
            if (dsSGK.get(i).kiemTraMa(ma)) {
                dsSGK.remove(i);
                System.out.println("Da xoa sach giao khoa co ma: " + ma);
                return;
            }
        }
        for (int i = 0; i < dsSTK.size(); i++) {
            if (dsSTK.get(i).kiemTraMa(ma)) {
                dsSTK.remove(i);
                System.out.println("Da xoa sach tham khao co ma: " + ma);
                return;
            }
        }
        System.out.println("Khong tim thay ma sach: " + ma);
    }

    public void capNhat() {
        System.out.print("Nhap ma sach can cap nhat: ");
        String ma = sc.nextLine();
        for (SachGiaoKhoa sgk : dsSGK) {
            if (sgk.kiemTraMa(ma)) {
                System.out.println("Nhap thong tin moi:");
                sgk.Nhap(sc);
                System.out.println("Cap nhat thanh cong!");
                return;
            }
        }
        for (SachThamKhao stk : dsSTK) {
            if (stk.kiemTraMa(ma)) {
                System.out.println("Nhap thong tin moi:");
                stk.Nhap(sc);
                System.out.println("Cap nhat thanh cong!");
                return;
            }
        }
        System.out.println("Khong tim thay ma sach: " + ma);
    }

    public void xuatDanhSach() {
        System.out.println("DANH SACH SACH GIAO KHOA:");
        for (SachGiaoKhoa sgk : dsSGK) {
            sgk.Xuat();
        }
        System.out.println("DANH SACH SACH THAM KHAO:");
        for (SachThamKhao stk : dsSTK) {
            stk.Xuat();
        }
    }
}
