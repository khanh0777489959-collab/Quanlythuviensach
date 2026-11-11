package BTT7;

import java.util.Scanner;

class Sach {
    public String maSach;
    public String tieuDe;
    public String tacGia;
    int namXuatBan;
    int soLuong;

    public Sach() {
    }

    public Sach(String maSach, String tieuDe, String tacGia, int namXuatBan, int soLuong) {
        this.maSach = maSach;
        this.tieuDe = tieuDe;
        this.tacGia = tacGia;
        this.namXuatBan = namXuatBan;
        this.soLuong = soLuong;
    }

    public void nhap() {
        Scanner sc = new Scanner(System.in);
        System.out.println("nhap ma sach: ");
        this.maSach = sc.nextLine();
        System.out.println("nhap ten sach: ");
        this.tieuDe = sc.nextLine();
        System.out.println("nhap tac gia: ");
        this.tacGia = sc.nextLine();
        System.out.println("nhap nam xuat ban: ");
        this.namXuatBan = sc.nextInt();
        System.out.println("nhap so luong: ");
        this.soLuong = sc.nextInt();
    }

    public void hienThiThongTin() {
        System.out.println("ma sach: " + maSach);
        System.out.println("ten sach: " + tieuDe);
        System.out.println("tac gia: " + tacGia);
        System.out.println("nam xuat ban: " + namXuatBan);
        System.out.println("so luong: " + soLuong);
    }

    public void HienThiThongTin() {
        hienThiThongTin();
    }
}