public class SachGiaoKhoa extends Sach {
    private boolean tinhTrangMoiCu; // true: sách mới, false: sách cũ

    public SachGiaoKhoa(String maSach, String tenSach, double donGia, int soLuong, boolean tinhTrangMoiCu) {
        super(maSach, tenSach, donGia, soLuong);
        this.tinhTrangMoiCu = tinhTrangMoiCu;
    }

    public boolean isTinhTrangMoiCu() {
        return tinhTrangMoiCu;
    }

    // Sách mới tính đủ giá, sách cũ tính 50%
    @Override
    public double tinhThanhTien() {
        double tien = getSoLuong() * getDonGia();
        return tinhTrangMoiCu ? tien : tien * 0.5;
    }

    @Override
    public String toString() {
        return "[Giao khoa] " + super.toString() + " | Tinh trang: " + (tinhTrangMoiCu ? "moi" : "cu");
    }
}