import java.util.Scanner;

public class Sach {
    protected String maSach;
    protected String ngayNhap;
    protected double donGia;
    protected int soLuong;
    protected String nhaXuatBan;

    // Constructor mặc định (dùng khi new rồi mới nhập thông tin)
    public Sach() {
    }

    public Sach(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan) {
        this.maSach = maSach;
        this.ngayNhap = ngayNhap;
        this.donGia = donGia;
        this.soLuong = soLuong;
        this.nhaXuatBan = nhaXuatBan;
    }

    public void nhapThongTin(Scanner sc) {
        System.out.println("Nhập mã sách: ");
        maSach = sc.nextLine();
        System.out.println("Nhập ngày nhập (dd/mm/yyyy): ");
        ngayNhap = sc.nextLine();
        System.out.println("Nhập đơn giá: ");
        donGia = Double.parseDouble(sc.nextLine());
        System.out.println("Nhập số lượng: ");
        soLuong = Integer.parseInt(sc.nextLine());
        System.out.println("Nhập nhà xuất bản: ");
        nhaXuatBan = sc.nextLine();
    }

    public double tinhThanhTien() {
        return 0;
    }

    public void inThongTinSach() {
        System.out.println("Mã sách là: " + maSach);
        System.out.println("Ngày nhập là: " + ngayNhap);
        System.out.println("Đơn giá là: " + donGia);
        System.out.println("Số lượng là: " + soLuong);
        System.out.println("Nhà xuất bản là: " + nhaXuatBan);
    }
}
