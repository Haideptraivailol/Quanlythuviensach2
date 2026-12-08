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

    // Thêm mới, không cho trùng mã
    public boolean them(Sach sach) {
        if (timSach(sach.getMaSach()) != null) {
            return false;
        }
        ds.add(sach);
        return true;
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