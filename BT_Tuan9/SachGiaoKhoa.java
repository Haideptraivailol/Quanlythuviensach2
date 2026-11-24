import java.util.Scanner;

public class SachGiaoKhoa extends Sach {
    public String tinhTrang;

    public SachGiaoKhoa() {
        super();
    }

    public SachGiaoKhoa(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan, String tinhTrang) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.tinhTrang = tinhTrang;
    }

    @Override
    public void nhapThongTin(Scanner sc) {
        super.nhapThongTin(sc);
        System.out.println("Nhập tình trạng (Mới/Cũ): ");
        this.tinhTrang = sc.nextLine();
    }

    @Override
    public double tinhThanhTien() {
        if (tinhTrang.equalsIgnoreCase("Mới") || tinhTrang.equalsIgnoreCase("Moi"))
            return soLuong * donGia;
        else
            return soLuong * donGia * 0.5;
    }

    @Override
    public void inThongTinSach() {
        super.inThongTinSach();
        System.out.println("Tình trạng: " + tinhTrang);
        System.out.println("Thành tiền: " + tinhThanhTien());
    }
}
