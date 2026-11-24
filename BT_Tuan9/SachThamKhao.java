import java.util.Scanner;

public class SachThamKhao extends Sach {
    public double thue;

    public SachThamKhao() {
        super();
    }

    public SachThamKhao(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan, double thue) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.thue = thue;
    }

    @Override
    public void nhapThongTin(Scanner sc) {
        super.nhapThongTin(sc);
        System.out.println("Nhập tiền thuế: ");
        thue = Double.parseDouble(sc.nextLine());
    }

    @Override
    public double tinhThanhTien() {
        return soLuong * donGia + thue;
    }

    @Override
    public void inThongTinSach() {
        super.inThongTinSach();
        System.out.println("Thuế: " + thue);
        System.out.println("Thành tiền: " + tinhThanhTien());
    }
}
