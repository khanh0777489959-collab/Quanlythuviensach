import java.util.ArrayList;
import java.util.Scanner;

public class BTT6 {
    public static void bai1MangSoLuong(Scanner sc) {
        int[] soLuong = new int[5];
        System.out.println("\n=== BAI 1: MANG SO LUONG 5 CUON SACH ===");
        for (int i = 0; i < soLuong.length; i++) {
            System.out.print("Nhap so luong cuon sach thu " + (i + 1) + ": ");
            soLuong[i] = Integer.parseInt(sc.nextLine());
        }

        int tong = 0;
        int max = soLuong[0];
        System.out.print("Danh sach so luong: ");
        for (int i = 0; i < soLuong.length; i++) {
            System.out.print(soLuong[i] + (i < soLuong.length - 1 ? ", " : "\n"));
            tong += soLuong[i];
            if (soLuong[i] > max) {
                max = soLuong[i];
            }
        }
        System.out.println("Tong so luong: " + tong);
        System.out.println("So luong lon nhat: " + max);
    }

    public static void bai2QuanLyMaSach(Scanner sc) {
        ArrayList<String> dsMaSach = new ArrayList<>();
        int chon;
        do {
            System.out.println("\n=== BAI 2: QUAN LY MA SACH (ArrayList<String>) ===");
            System.out.println("1. Them ma sach");
            System.out.println("2. Hien thi danh sach ma sach");
            System.out.println("3. Tim ma sach");
            System.out.println("4. Xoa ma sach");
            System.out.println("0. Quay lai");
            System.out.print("Chon chuc nang: ");
            chon = Integer.parseInt(sc.nextLine());

            switch (chon) {
                case 1:
                    System.out.print("Nhap ma sach can them: ");
                    dsMaSach.add(sc.nextLine());
                    System.out.println("Da them ma sach!");
                    break;
                case 2:
                    if (dsMaSach.isEmpty()) {
                        System.out.println("Danh sach ma sach dang rong!");
                    } else {
                        System.out.println("Danh sach ma sach:");
                        for (int i = 0; i < dsMaSach.size(); i++) {
                            System.out.println((i + 1) + ". " + dsMaSach.get(i));
                        }
                    }
                    break;
                case 3:
                    System.out.print("Nhap ma sach can tim: ");
                    String maTim = sc.nextLine();
                    if (dsMaSach.contains(maTim)) {
                        System.out.println("Tim thay ma sach: " + maTim);
                    } else {
                        System.out.println("Khong tim thay ma sach: " + maTim);
                    }
                    break;
                case 4:
                    System.out.print("Nhap ma sach can xoa: ");
                    String maXoa = sc.nextLine();
                    if (dsMaSach.remove(maXoa)) {
                        System.out.println("Da xoa ma sach: " + maXoa);
                    } else {
                        System.out.println("Khong tim thay ma sach de xoa!");
                    }
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        } while (chon != 0);
    }

    private static String taoChuoiSach(Scanner sc) {
        System.out.print("Nhap ma sach: ");
        String ma = sc.nextLine();
        System.out.print("Nhap ten sach: ");
        String ten = sc.nextLine();
        System.out.print("Nhap don gia: ");
        double donGia = Double.parseDouble(sc.nextLine());
        System.out.print("Nhap so luong: ");
        int soLuong = Integer.parseInt(sc.nextLine());
        return ma + "|" + ten + "|" + donGia + "|" + soLuong;
    }

    private static void inThongTinSach(String sachStr) {
        String[] parts = sachStr.split("\\|");
        System.out.println("Ma sach: " + parts[0]
                + " | Ten sach: " + parts[1]
                + " | Don gia: " + parts[2]
                + " | So luong: " + parts[3]);
    }

    public static void bai3Va4MenuQuanLySach(Scanner sc) {
        ArrayList<String> danhSachSach = new ArrayList<>();
        int chon;

        do {
            System.out.println("\n=== BAI 3 & 4: MENU QUAN LY SACH ===");
            System.out.println("1. Them sach");
            System.out.println("2. Hien thi sach");
            System.out.println("3. Tim sach");
            System.out.println("4. Xoa sach");
            System.out.println("5. Sua sach");
            System.out.println("6. Tinh tong so luong");
            System.out.println("7. Tinh tong gia tri");
            System.out.println("8. Thoat");
            System.out.print("Chon chuc nang: ");
            chon = Integer.parseInt(sc.nextLine());

            switch (chon) {
                case 1:
                    danhSachSach.add(taoChuoiSach(sc));
                    System.out.println("Da them sach thanh cong!");
                    break;
                case 2:
                    if (danhSachSach.isEmpty()) {
                        System.out.println("Danh sach sach dang rong!");
                    } else {
                        System.out.println("=== DANH SACH SACH ===");
                        for (String s : danhSachSach) {
                            inThongTinSach(s);
                        }
                    }
                    break;
                case 3:
                    System.out.print("Nhap ma sach can tim: ");
                    String maTim = sc.nextLine();
                    boolean timThay = false;
                    for (String s : danhSachSach) {
                        String[] parts = s.split("\\|");
                        if (parts[0].equalsIgnoreCase(maTim)) {
                            inThongTinSach(s);
                            timThay = true;
                            break;
                        }
                    }
                    if (!timThay) {
                        System.out.println("Khong tim thay ma sach: " + maTim);
                    }
                    break;
                case 4:
                    System.out.print("Nhap ma sach can xoa: ");
                    String maXoa = sc.nextLine();
                    boolean daXoa = false;
                    for (int i = 0; i < danhSachSach.size(); i++) {
                        String[] parts = danhSachSach.get(i).split("\\|");
                        if (parts[0].equalsIgnoreCase(maXoa)) {
                            danhSachSach.remove(i);
                            System.out.println("Da xoa sach co ma: " + maXoa);
                            daXoa = true;
                            break;
                        }
                    }
                    if (!daXoa) {
                        System.out.println("Khong tim thay ma sach: " + maXoa);
                    }
                    break;
                case 5:
                    System.out.print("Nhap ma sach can sua: ");
                    String maSua = sc.nextLine();
                    boolean daSua = false;
                    for (int i = 0; i < danhSachSach.size(); i++) {
                        String[] parts = danhSachSach.get(i).split("\\|");
                        if (parts[0].equalsIgnoreCase(maSua)) {
                            System.out.println("Nhap thong tin moi:");
                            danhSachSach.set(i, taoChuoiSach(sc));
                            System.out.println("Da cap nhat sach thanh cong!");
                            daSua = true;
                            break;
                        }
                    }
                    if (!daSua) {
                        System.out.println("Khong tim thay ma sach: " + maSua);
                    }
                    break;
                case 6:
                    int tongSoLuong = 0;
                    for (String s : danhSachSach) {
                        String[] parts = s.split("\\|");
                        tongSoLuong += Integer.parseInt(parts[3]);
                    }
                    System.out.println("Tong so luong sach: " + tongSoLuong);
                    break;
                case 7:
                    double tongGiaTri = 0;
                    for (String s : danhSachSach) {
                        String[] parts = s.split("\\|");
                        double donGia = Double.parseDouble(parts[2]);
                        int soLuong = Integer.parseInt(parts[3]);
                        tongGiaTri += donGia * soLuong;
                    }
                    System.out.println("Tong gia tri sach: " + tongGiaTri);
                    break;
                case 8:
                    System.out.println("Thoat menu quan ly sach!");
                    break;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        } while (chon != 8);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int chon;

        do {
            System.out.println("\n=== BAI THUC HANH TUAN 6 ===");
            System.out.println("1. Bai 1: Mang int[] soLuong (5 cuon sach)");
            System.out.println("2. Bai 2: ArrayList<String> quan ly ma sach");
            System.out.println("3. Bai 3 & Bai 4: Menu hoan chinh quan ly sach");
            System.out.println("0. Thoat");
            System.out.print("Chon bai thuc hanh: ");
            chon = Integer.parseInt(sc.nextLine());

            switch (chon) {
                case 1:
                    bai1MangSoLuong(sc);
                    break;
                case 2:
                    bai2QuanLyMaSach(sc);
                    break;
                case 3:
                    bai3Va4MenuQuanLySach(sc);
                    break;
                case 0:
                    System.out.println("Da thoat chuong trinh!");
                    break;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        } while (chon != 0);

        sc.close();
    }
}
