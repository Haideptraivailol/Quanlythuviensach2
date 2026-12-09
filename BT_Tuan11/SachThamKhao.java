public class SachThamKhao extends Sach {
    private double thue; // tiền thuế của cả lô sách

    public SachThamKhao(String maSach, String tenSach, double donGia, int soLuong, double thue) {
        super(maSach, tenSach, donGia, soLuong);
        this.thue = thue;
    }

    public double getThue() {
        return thue;
    }

    // Thành tiền = số lượng * đơn giá + thuế
    @Override
    public double tinhThanhTien() {
        return getSoLuong() * getDonGia() + thue;
    }

    @Override
    public String toString() {
        return "[Tham khao] " + super.toString() + String.format(" | Thue: %.0f", thue);
    }
}