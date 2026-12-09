import java.util.ArrayList;

public class DSSach {
    private ArrayList<Sach> ds = new ArrayList<>();

    // Tìm sách theo mã, không có thì trả về null
    public Sach timSach(String maSach) {
        for (Sach s : ds) {
            if (s.getMaSach().equalsIgnoreCase(maSach)) {
                return s;
            }
        }
        return null;
    }

    // ===== NẠP CHỒNG (overloading): cùng tên themSach, khác tham số =====

    // Phiên bản 1: thêm đối tượng Sach đã tạo sẵn, không cho trùng mã
    public boolean themSach(Sach sach) {
        if (timSach(sach.getMaSach()) != null) {
            return false;
        }
        ds.add(sach);
        return true;
    }

    // Phiên bản 2: tạo và thêm sách tham khảo (tham số cuối là double thue)
    public boolean themSach(String maSach, String tenSach, double donGia, int soLuong, double thue) {
        return themSach(new SachThamKhao(maSach, tenSach, donGia, soLuong, thue));
    }

    // Phiên bản 3: tạo và thêm sách giáo khoa (tham số cuối là boolean tinhTrangMoiCu)
    public boolean themSach(String maSach, String tenSach, double donGia, int soLuong, boolean tinhTrangMoiCu) {
        return themSach(new SachGiaoKhoa(maSach, tenSach, donGia, soLuong, tinhTrangMoiCu));
    }

    // Tổng tiền tất cả sách
    // ĐA HÌNH: s.tinhThanhTien() tự gọi đúng công thức của từng loại sách
    public double tongTien() {
        double tong = 0;
        for (Sach s : ds) {
            tong += s.tinhThanhTien();
        }
        return tong;
    }

    public boolean xoa(String maSach) {
        Sach s = timSach(maSach);
        if (s == null) {
            return false;
        }
        ds.remove(s);
        return true;
    }

    public boolean capNhat(String maSach, String tenMoi, double giaMoi, int slMoi) {
        Sach s = timSach(maSach);
        if (s == null) {
            return false;
        }
        s.setTenSach(tenMoi);
        s.setDonGia(giaMoi);
        s.setSoLuong(slMoi);
        return true;
    }

    public void hienThi() {
        if (ds.isEmpty()) {
            System.out.println("Danh sach rong.");
            return;
        }
        for (Sach s : ds) {
            System.out.println(s);
        }
    }

    // Xuất chi tiết từng sách: UPCASTING + DOWNCASTING
    public void xuatChiTiet() {
        for (Sach s : ds) {                       // upcasting: mọi sách đều được xem là kiểu Sach
            System.out.println("Ma: " + s.getMaSach() + " | Thanh tien: " + s.tinhThanhTien());

            // s chỉ gọi được hàm của Sach, muốn gọi hàm riêng của lớp con thì phải ép kiểu xuống
            if (s instanceof SachGiaoKhoa) {      // kiểm tra trước để tránh lỗi ClassCastException
                SachGiaoKhoa gk = (SachGiaoKhoa) s;   // downcasting
                System.out.println("   -> Sach giao khoa, tinh trang: " + (gk.isTinhTrangMoiCu() ? "moi" : "cu"));
            } else if (s instanceof SachThamKhao) {
                SachThamKhao tk = (SachThamKhao) s;   // downcasting
                System.out.println("   -> Sach tham khao, thue: " + tk.getThue());
            }
        }
    }

    // Thống kê theo loại sách
    public void thongKe() {
        int dauGK = 0, cuonGK = 0, dauTK = 0, cuonTK = 0;
        double tienGK = 0, tienTK = 0;

        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa) {
                dauGK++;
                cuonGK += s.getSoLuong();
                tienGK += s.tinhThanhTien();
            } else if (s instanceof SachThamKhao) {
                dauTK++;
                cuonTK += s.getSoLuong();
                tienTK += s.tinhThanhTien();
            }
        }

        System.out.printf("Giao khoa: %d dau sach, %d cuon, tong tien %.0f%n", dauGK, cuonGK, tienGK);
        System.out.printf("Tham khao: %d dau sach, %d cuon, tong tien %.0f%n", dauTK, cuonTK, tienTK);
    }
}