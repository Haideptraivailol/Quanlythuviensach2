// Lớp trừu tượng: không tạo đối tượng trực tiếp từ Sach
public abstract class Sach implements IThanhtien {
    private String maSach;
    private String tenSach;
    private double donGia;
    private int soLuong;

    public Sach(String maSach, String tenSach, double donGia, int soLuong) {
        this.maSach = maSach;
        this.tenSach = tenSach;
        this.donGia = donGia;
        this.soLuong = soLuong;
    }

    public String getMaSach() {
        return maSach;
    }

    public double getDonGia() {
        return donGia;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setTenSach(String tenSach) {
        this.tenSach = tenSach;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    @Override
    public String toString() {
        return String.format("Ma: %s | Ten: %s | Don gia: %.0f | SL: %d | Thanh tien: %.0f",
                maSach, tenSach, donGia, soLuong, tinhThanhTien());
    }
}