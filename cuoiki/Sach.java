package cuoiki;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Scanner;

public abstract class Sach implements ITinhTien {
    private String maSach;
    private Date ngayNhap;
    private double donGia;
    private int soLuong;
    private int namXuatBan;
    private String nhaXuatBan;

    public Sach() {
    }

    public Sach(String maSach, Date ngayNhap, double donGia, int soLuong, int namXuatBan, String nhaXuatBan) {
        setMaSach(maSach);
        setNgayNhap(ngayNhap);
        setDonGia(donGia);
        setSoLuong(soLuong);
        setNamXuatBan(namXuatBan);
        setNhaXuatBan(nhaXuatBan);
    }

    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) {
        if (maSach == null || maSach.trim().isEmpty()) {
            throw new IllegalArgumentException("Ma sach khong duoc de trong!");
        }
        this.maSach = maSach.trim();
    }

    public Date getNgayNhap() {
        return ngayNhap;
    }

    public void setNgayNhap(Date ngayNhap) {
        if (ngayNhap == null) {
            throw new IllegalArgumentException("Ngay nhap khong duoc de trong!");
        }
        this.ngayNhap = ngayNhap;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        if (donGia < 0) {
            throw new IllegalArgumentException("Don gia khong duoc am!");
        }
        this.donGia = donGia;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        if (soLuong <= 0) {
            throw new IllegalArgumentException("So luong phai lon hon 0!");
        }
        this.soLuong = soLuong;
    }

    public int getNamXuatBan() {
        return namXuatBan;
    }

    public void setNamXuatBan(int namXuatBan) {
        int namHienTai = Calendar.getInstance().get(Calendar.YEAR);
        if (namXuatBan < 1000 || namXuatBan > namHienTai) {
            throw new IllegalArgumentException("Nam xuat ban phai tu 1000 den " + namHienTai + "!");
        }
        this.namXuatBan = namXuatBan;
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }

    public void setNhaXuatBan(String nhaXuatBan) {
        if (nhaXuatBan == null || nhaXuatBan.trim().isEmpty()) {
            throw new IllegalArgumentException("Nha xuat ban khong duoc de trong!");
        }
        this.nhaXuatBan = nhaXuatBan.trim();
    }

    public boolean kiemTraMa(String ma) {
        return this.maSach != null && ma != null && this.maSach.equalsIgnoreCase(ma.trim());
    }

    public void Nhap(Scanner sc) {
        System.out.print("Nhap ma sach: ");
        setMaSach(sc.nextLine());

        SimpleDateFormat d = new SimpleDateFormat("dd/MM/yyyy");
        d.setLenient(false);
        System.out.print("Nhap ngay nhap (dd/MM/yyyy): ");
        try {
            setNgayNhap(d.parse(sc.nextLine().trim()));
        } catch (ParseException e) {
            throw new IllegalArgumentException("Ngay nhap khong dung dinh dang dd/MM/yyyy!");
        }

        System.out.print("Nhap don gia: ");
        try {
            setDonGia(Double.parseDouble(sc.nextLine().trim()));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Don gia phai la so!");
        }

        System.out.print("Nhap so luong: ");
        try {
            setSoLuong(Integer.parseInt(sc.nextLine().trim()));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("So luong phai la so nguyen!");
        }

        System.out.print("Nhap nam xuat ban: ");
        try {
            setNamXuatBan(Integer.parseInt(sc.nextLine().trim()));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Nam xuat ban phai la so nguyen!");
        }

        System.out.print("Nhap nha xuat ban: ");
        setNhaXuatBan(sc.nextLine());
    }

    public void Xuat() {
        System.out.println(this.toString());
    }

    protected String formatNgayNhap() {
        SimpleDateFormat d = new SimpleDateFormat("dd/MM/yyyy");
        return (this.ngayNhap != null) ? d.format(this.ngayNhap) : "N/A";
    }

    public abstract String toFileString();

    @Override
    public abstract double tinhThanhTien();

    @Override
    public String toString() {
        return "Ma sach: " + maSach
                + " | Ngay nhap: " + formatNgayNhap()
                + " | Don gia: " + donGia
                + " | So luong: " + soLuong
                + " | Nam XB: " + namXuatBan
                + " | NXB: " + nhaXuatBan;
    }
}
