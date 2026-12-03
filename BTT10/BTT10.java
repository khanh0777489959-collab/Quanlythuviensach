package BTT10;

import java.util.Scanner;

public class BTT10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DSSach ds = new DSSach(sc);

        while (true) {
            System.out.println("\n1. Them moi sach");
            System.out.println("2. Xoa sach");
            System.out.println("3. Cap nhat sach");
            System.out.println("4. Xuat danh sach");
            System.out.println("5. Thong ke theo loai sach");
            System.out.println("0. Thoat");
            System.out.print("Chon chuc nang: ");
            int chon = Integer.parseInt(sc.nextLine());

            switch (chon) {
                case 1:
                    ds.themMoi();
                    break;
                case 2:
                    ds.xoa();
                    break;
                case 3:
                    ds.capNhat();
                    break;
                case 4:
                    ds.xuatDanhSach();
                    break;
                case 5:
                    ds.thongKeTheoLoai();
                    break;
                case 0:
                    sc.close();
                    return;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        }
    }
}
