import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Sach> danhSach = new ArrayList<>();

        danhSach.add(new SachGiaoKhoa("SGK01", "Toán 12", 25000, 10, true));
        danhSach.add(new SachGiaoKhoa("SGK02", "Vật Lý 12", 20000, 5, false));
        danhSach.add(new SachThamKhao("STK01", "Lập trình Java", 120000, 3, 15000));

        double tongThanhTien = 0;
        for (Sach s : danhSach) {
            System.out.println(s);
            tongThanhTien += s.tinhThanhTien();
        }

        System.out.println("---------------------------");
        System.out.println("Tổng thành tiền: " + tongThanhTien);
    }
}