package BTT7;

import java.util.ArrayList;

public class Test {
    public static void main(String[] args) {
        Sach s1 = new Sach("S01", "LẬP TRÌNH HƯỚNG ĐỐI TƯỢNG", "Nguyễn Văn A", 2026, 11);
        s1.hienThiThongTin();

        ArrayList<Sach> danhSach = new ArrayList<>();
        danhSach.add(s1);
        danhSach.add(new Sach("S02", "LẬP TRÌNH C", "ĐỘ MIXI", 2026, 10));
        danhSach.add(new Sach("S03", "CƠ SỞ DỮ LIỆU", "BÁC GẤU", 2026, 9));

        for (Sach s : danhSach) {
            s.HienThiThongTin();
        }
        System.out.println("Tổng số đầu sách: " + danhSach.size());
    }
}