public class SachGiaoKhoa extends Sach {
    private boolean sachMoi; // true: sách mới, false: sách cũ

    public SachGiaoKhoa(String maSach, String tenSach, double donGia, int soLuong, boolean sachMoi) {
        super(maSach, tenSach, donGia, soLuong);
        this.sachMoi = sachMoi;
    }

    // Sách mới tính đủ giá, sách cũ tính 50%
    @Override
    public double tinhThanhTien() {
        double tien = getSoLuong() * getDonGia();
        return sachMoi ? tien : tien * 0.5;
    }

    @Override
    public String toString() {
        return "[Giao khoa] " + super.toString() + " | Tinh trang: " + (sachMoi ? "moi" : "cu");
    }
}