public class SachGiaoKhoa extends Sach {
    private boolean laSachMoi; // true: sách mới, false: sách cũ

    public SachGiaoKhoa(String maSach, String tenSach, double donGia, int soLuong, boolean laSachMoi) {
        super(maSach, tenSach, donGia, soLuong);
        this.laSachMoi = laSachMoi;
    }

    @Override
    public double tinhThanhTien() {
        if (laSachMoi) {
            return soLuong * donGia;
        }
        return soLuong * donGia * 0.5;
    }

    @Override
    public String toString() {
        return "[Sách giáo khoa - " + (laSachMoi ? "Mới" : "Cũ") + "] " + super.toString();
    }
}