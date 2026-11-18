package BTT9;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

public class SACH {
    protected String MaSach;
    protected Date NgayNhap;
    protected double DonGia;
    protected int SoLuong;
    protected String NhaXuatBan;
    protected Scanner sc = new Scanner(System.in);

    public SACH() {
    }

    public SACH(String maSach, Date ngayNhap, double donGia, int soLuong, String nhaXuatBan) {
        super();
        this.MaSach = maSach;
        this.NgayNhap = ngayNhap;
        this.DonGia = donGia;
        this.SoLuong = soLuong;
        this.NhaXuatBan = nhaXuatBan;
    }

    public String getMaSach() {
        return MaSach;
    }

    public void setMaSach(String maSach) {
        MaSach = maSach;
    }

    public Date getNgayNhap() {
        return NgayNhap;
    }

    public void setNgayNhap(Date ngayNhap) {
        NgayNhap = ngayNhap;
    }

    public double getDonGia() {
        return DonGia;
    }

    public void setDonGia(double donGia) {
        DonGia = donGia;
    }

    public int getSoLuong() {
        return SoLuong;
    }

    public void setSoLuong(int soLuong) {
        SoLuong = soLuong;
    }

    public String getNhaXuatBan() {
        return NhaXuatBan;
    }

    public void setNhaXuatBan(String nhaXuatBan) {
        NhaXuatBan = nhaXuatBan;
    }

    public void Nhap() {
        System.out.print("Nhap ma sach: ");
        this.MaSach = sc.nextLine();

        try {
            SimpleDateFormat d = new SimpleDateFormat("dd/MM/yyyy");
            System.out.print("Nhap ngay nhap (dd/MM/yyyy): ");
            this.NgayNhap = d.parse(sc.nextLine());
        } catch (Exception e) {
            this.NgayNhap = new Date();
        }

        System.out.print("Nhap don gia: ");
        this.DonGia = Double.parseDouble(sc.nextLine());

        System.out.print("Nhap so luong: ");
        this.SoLuong = Integer.parseInt(sc.nextLine());

        System.out.print("Nhap nha xuat ban: ");
        this.NhaXuatBan = sc.nextLine();
    }

    public void Xuat() {
        SimpleDateFormat d = new SimpleDateFormat("dd/MM/yyyy");
        String strNgay = (this.NgayNhap != null) ? d.format(this.NgayNhap) : "N/A";
        System.out.println("Ma sach: " + this.MaSach);
        System.out.println("Ngay nhap: " + strNgay);
        System.out.println("Don gia: " + this.DonGia);
        System.out.println("So luong: " + this.SoLuong);
        System.out.println("Nha xuat ban: " + this.NhaXuatBan);
    }

    public double thanhTien() {
        return 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<SACHGIAOKHOA> dsSGK = new ArrayList<>();
        ArrayList<SACHTHAMKHAO> dsSTK = new ArrayList<>();

        System.out.print("Nhap so luong sach giao khoa: ");
        int n = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < n; i++) {
            System.out.println("\nNhap sach giao khoa thu " + (i + 1) + ":");
            SACHGIAOKHOA sgk = new SACHGIAOKHOA();
            sgk.Nhap();
            dsSGK.add(sgk);
        }

        System.out.print("\nNhap so luong sach tham khao: ");
        int m = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < m; i++) {
            System.out.println("\nNhap sach tham khao thu " + (i + 1) + ":");
            SACHTHAMKHAO stk = new SACHTHAMKHAO();
            stk.Nhap();
            dsSTK.add(stk);
        }

        System.out.println("\nDANH SACH SACH GIAO KHOA:");
        for (SACHGIAOKHOA sgk : dsSGK) {
            sgk.Xuat();
        }

        System.out.println("\nDANH SACH SACH THAM KHAO:");
        for (SACHTHAMKHAO stk : dsSTK) {
            stk.Xuat();
        }

        double tongTienSGK = 0;
        for (SACHGIAOKHOA sgk : dsSGK) {
            tongTienSGK += sgk.thanhTien();
        }

        double tongTienSTK = 0;
        for (SACHTHAMKHAO stk : dsSTK) {
            tongTienSTK += stk.thanhTien();
        }

        System.out.println("Tong thanh tien Sach Giao Khoa: " + tongTienSGK);
        System.out.println("Tong thanh tien Sach Tham Khao: " + tongTienSTK);

        double tongDonGiaSTK = 0;
        for (SACHTHAMKHAO stk : dsSTK) {
            tongDonGiaSTK += stk.getDonGia();
        }
        if (!dsSTK.isEmpty()) {
            double tbcDonGia = tongDonGiaSTK / dsSTK.size();
            System.out.println("Trung binh cong don gia Sach Tham Khao: " + tbcDonGia);
        } else {
            System.out.println("Khong co sach tham khao.");
        }

        System.out.print("\nNhap ten Nha Xuat Ban can tim: ");
        String nxbX = sc.nextLine();
        System.out.println("Ket qua tim kiem SGK cua NXB: " + nxbX);
        boolean timThay = false;
        for (SACHGIAOKHOA sgk : dsSGK) {
            if (sgk.getNhaXuatBan().equalsIgnoreCase(nxbX)) {
                sgk.Xuat();
                timThay = true;
            }
        }
        if (!timThay) {
            System.out.println("Khong tim thay sach giao khoa cua NXB: " + nxbX);
        }
    }
}

class SACHGIAOKHOA extends SACH {
    private String TinhTrang;

    public SACHGIAOKHOA() {
        super();
    }

    public SACHGIAOKHOA(String maSach, Date ngayNhap, double donGia, int soLuong, String nhaXuatBan, String tinhTrang) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.TinhTrang = tinhTrang;
    }

    public String getTinhTrang() {
        return TinhTrang;
    }

    public void setTinhTrang(String tinhTrang) {
        TinhTrang = tinhTrang;
    }

    @Override
    public void Nhap() {
        super.Nhap();
        System.out.print("Nhap tinh trang (moi/cu): ");
        this.TinhTrang = sc.nextLine();
    }

    @Override
    public double thanhTien() {
        if (this.TinhTrang.equalsIgnoreCase("moi")) {
            return this.SoLuong * this.DonGia;
        } else {
            return this.SoLuong * this.DonGia * 0.5;
        }
    }

    @Override
    public void Xuat() {
        super.Xuat();
        System.out.println("Tinh trang: " + this.TinhTrang);
        System.out.println("Thanh tien: " + this.thanhTien());
    }
}

class SACHTHAMKHAO extends SACH {
    private double Thue;

    public SACHTHAMKHAO() {
        super();
    }

    public SACHTHAMKHAO(String maSach, Date ngayNhap, double donGia, int soLuong, String nhaXuatBan, double thue) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.Thue = thue;
    }

    public double getThue() {
        return Thue;
    }

    public void setThue(double thue) {
        Thue = thue;
    }

    @Override
    public void Nhap() {
        super.Nhap();
        System.out.print("Nhap thue: ");
        this.Thue = Double.parseDouble(sc.nextLine());
    }

    @Override
    public double thanhTien() {
        return (this.SoLuong * this.DonGia) + this.Thue;
    }

    @Override
    public void Xuat() {
        super.Xuat();
        System.out.println("Thue: " + this.Thue);
        System.out.println("Thanh tien: " + this.thanhTien());
    }
}
