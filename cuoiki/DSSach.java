package cuoiki;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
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

    public ArrayList<Sach> getDsSach() {
        return dsSach;
    }

    private Sach timTheoMa(String ma) {
        for (Sach s : dsSach) {
            if (s.kiemTraMa(ma)) {
                return s;
            }
        }
        return null;
    }

    public void themSach(Sach s) {
        if (s == null) {
            throw new IllegalArgumentException("Sach khong hop le!");
        }
        if (timTheoMa(s.getMaSach()) != null) {
            throw new IllegalArgumentException("Ma sach '" + s.getMaSach() + "' da ton tai!");
        }
        dsSach.add(s);
    }

    public void themSach(String maSach, Date ngayNhap, double donGia, int soLuong, int namXuatBan,
            String nhaXuatBan, double thue) {
        SachThamKhao stk = new SachThamKhao(maSach, ngayNhap, donGia, soLuong, namXuatBan, nhaXuatBan, thue);
        themSach(stk);
    }

    public void themSach(String maSach, Date ngayNhap, double donGia, int soLuong, int namXuatBan,
            String nhaXuatBan, String tinhTrangMoiCu) {
        SachGiaoKhoa sgk = new SachGiaoKhoa(maSach, ngayNhap, donGia, soLuong, namXuatBan, nhaXuatBan, tinhTrangMoiCu);
        themSach(sgk);
    }

    public void themMoi() {
        System.out.print("Chon loai sach (1: Sach Giao Khoa, 2: Sach Tham Khao): ");
        int loai;
        try {
            loai = Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Loai sach phai la 1 hoac 2!");
        }

        Sach s;
        if (loai == 1) {
            s = new SachGiaoKhoa();
        } else if (loai == 2) {
            s = new SachThamKhao();
        } else {
            throw new IllegalArgumentException("Loai sach khong hop le (chi chon 1 hoac 2)!");
        }

        s.Nhap(sc);
        themSach(s);
        System.out.println("Da them sach thanh cong!");
    }

    public Sach timKiem(String ma) throws Exception {
        if (ma == null || ma.trim().isEmpty()) {
            throw new IllegalArgumentException("Ma sach can tim khong duoc de trong!");
        }
        Sach s = timTheoMa(ma);
        if (s == null) {
            throw new Exception("Khong tim thay sach co ma: " + ma);
        }
        return s;
    }

    public void timKiem() {
        System.out.print("Nhap ma sach can tim: ");
        String ma = sc.nextLine();
        try {
            Sach s = timKiem(ma);
            System.out.println("Thong tin sach tim thay:");
            s.Xuat();
        } catch (Exception e) {
            System.out.println("Loi: " + e.getMessage());
        }
    }

    public void xoa() {
        System.out.print("Nhap ma sach can xoa: ");
        String ma = sc.nextLine();
        try {
            Sach s = timKiem(ma);
            dsSach.remove(s);
            System.out.println("Da xoa sach co ma: " + ma);
        } catch (Exception e) {
            System.out.println("Loi: " + e.getMessage());
        }
    }

    public void capNhat() {
        System.out.print("Nhap ma sach can cap nhat: ");
        String ma = sc.nextLine();
        try {
            Sach s = timKiem(ma);
            int viTri = dsSach.indexOf(s);
            System.out.println("Nhap thong tin moi:");

            Sach sachMoi;
            if (s instanceof SachGiaoKhoa) {
                sachMoi = new SachGiaoKhoa();
            } else {
                sachMoi = new SachThamKhao();
            }
            sachMoi.Nhap(sc);

            if (!sachMoi.getMaSach().equalsIgnoreCase(s.getMaSach())
                    && timTheoMa(sachMoi.getMaSach()) != null) {
                throw new IllegalArgumentException("Ma sach moi '" + sachMoi.getMaSach() + "' da ton tai!");
            }

            dsSach.set(viTri, sachMoi);
            System.out.println("Cap nhat thanh cong!");
        } catch (Exception e) {
            System.out.println("Loi: " + e.getMessage());
        }
    }

    public void xuatDanhSach() {
        if (dsSach.isEmpty()) {
            System.out.println("Danh sach sach dang trong!");
            return;
        }
        System.out.println("=== DANH SACH SACH GIAO KHOA ===");
        int demSGK = 0;
        for (Sach s : dsSach) {
            if (s instanceof SachGiaoKhoa) {
                s.Xuat();
                demSGK++;
            }
        }
        if (demSGK == 0) {
            System.out.println("(Khong co sach giao khoa)");
        }

        System.out.println("=== DANH SACH SACH THAM KHAO ===");
        int demSTK = 0;
        for (Sach s : dsSach) {
            if (s instanceof SachThamKhao) {
                s.Xuat();
                demSTK++;
            }
        }
        if (demSTK == 0) {
            System.out.println("(Khong co sach tham khao)");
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
        System.out.println("Tong thanh tien tat ca sach: " + tinhTongTien());
    }

    public double tinhTongTien() {
        double tongTien = 0;
        for (Sach s : dsSach) {
            tongTien += s.tinhThanhTien();
        }
        return tongTien;
    }

    public double tinhTrungBinhDonGiaSTK() throws Exception {
        double tongDonGia = 0;
        int demSTK = 0;
        for (Sach s : dsSach) {
            if (s instanceof SachThamKhao) {
                tongDonGia += s.getDonGia();
                demSTK++;
            }
        }
        if (demSTK == 0) {
            throw new Exception("Khong co sach tham khao nao de tinh trung binh don gia!");
        }
        return tongDonGia / demSTK;
    }

    public void xuatSGKTheoNXB() {
        System.out.print("Nhap ten nha xuat ban can loc: ");
        String nxb = sc.nextLine().trim();
        if (nxb.isEmpty()) {
            System.out.println("Loi: Ten nha xuat ban khong duoc de trong!");
            return;
        }
        boolean timThay = false;
        System.out.println("=== SACH GIAO KHOA CUA NXB: " + nxb + " ===");
        for (Sach s : dsSach) {
            if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().equalsIgnoreCase(nxb)) {
                s.Xuat();
                timThay = true;
            }
        }
        if (!timThay) {
            System.out.println("Khong tim thay sach giao khoa cua nha xuat ban: " + nxb);
        }
    }

    public void ghiFile(String tenFile) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(tenFile));
        try {
            for (Sach s : dsSach) {
                bw.write(s.toFileString());
                bw.newLine();
            }
        } finally {
            bw.close();
        }
    }

    public void docFile(String tenFile) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(tenFile));
        SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");
        df.setLenient(false);

        int soDongHopLe = 0;
        int soDongLoi = 0;
        int soThuTuDong = 0;

        try {
            String line;
            while ((line = br.readLine()) != null) {
                soThuTuDong++;
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }
                try {
                    String[] parts = line.split(";");
                    if (parts.length != 8) {
                        throw new IllegalArgumentException("Thieu hoac thua cot du lieu (can 8 cot)");
                    }

                    String loai = parts[0].trim();
                    String maSach = parts[1].trim();
                    Date ngayNhap = df.parse(parts[2].trim());
                    double donGia = Double.parseDouble(parts[3].trim());
                    int soLuong = Integer.parseInt(parts[4].trim());
                    int namXuatBan = Integer.parseInt(parts[5].trim());
                    String nhaXuatBan = parts[6].trim();
                    String thuocTinhRieng = parts[7].trim();

                    if (loai.equalsIgnoreCase("SGK")) {
                        themSach(maSach, ngayNhap, donGia, soLuong, namXuatBan, nhaXuatBan, thuocTinhRieng);
                    } else if (loai.equalsIgnoreCase("STK")) {
                        double thue = Double.parseDouble(thuocTinhRieng);
                        themSach(maSach, ngayNhap, donGia, soLuong, namXuatBan, nhaXuatBan, thue);
                    } else {
                        throw new IllegalArgumentException("Loai sach khong hop le: " + loai);
                    }
                    soDongHopLe++;
                } catch (Exception e) {
                    soDongLoi++;
                    System.out.println("Bo qua dong " + soThuTuDong + " bi loi: " + e.getMessage());
                }
            }
        } finally {
            br.close();
        }

        System.out.println("Doc file xong! Hop le: " + soDongHopLe + " | Loi bo qua: " + soDongLoi);
    }
}
