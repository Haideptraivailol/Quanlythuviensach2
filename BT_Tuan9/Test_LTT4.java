import java.util.ArrayList;
import java.util.Scanner;

public class Test_LTT4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Sach> danhSachSach = new ArrayList<>();

        System.out.println("Nhập tổng số lượng sách cần quản lý: ");
        int n = Integer.parseInt(sc.nextLine());

        // 1. Nhập danh sách các loại sách
        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Nhập thông tin cuốn sách thứ " + (i + 1) + " ---");
            System.out.println("Chọn loại sách (1 - Sách Giáo Khoa | 2 - Sách Tham Khảo): ");
            int loai = Integer.parseInt(sc.nextLine());

            Sach sach;
            if (loai == 1) {
                sach = new SachGiaoKhoa();
            } else {
                sach = new SachThamKhao();
            }
            sach.nhapThongTin(sc);
            danhSachSach.add(sach);
        }

        // 2. Xuất danh sách và tính tổng thành tiền cho từng loại
        double tongSGK = 0;
        double tongSTK = 0;
        double tongDonGiaSTK = 0;
        int demSTK = 0;

        System.out.println("\n========== DANH SÁCH CÁC LOẠI SÁCH ==========");
        for (Sach s : danhSachSach) {
            System.out.println("-----------------------------");
            s.inThongTinSach();

            if (s instanceof SachGiaoKhoa) {
                tongSGK += s.tinhThanhTien();
            } else if (s instanceof SachThamKhao) {
                tongSTK += s.tinhThanhTien();
                tongDonGiaSTK += s.donGia;
                demSTK++;
            }
        }

        System.out.println("\n========== TỔNG THÀNH TIỀN ==========");
        System.out.println("Tổng thành tiền sách giáo khoa: " + tongSGK);
        System.out.println("Tổng thành tiền sách tham khảo: " + tongSTK);

        // 3. Trung bình cộng đơn giá sách tham khảo
        System.out.println("\n========== TRUNG BÌNH ĐƠN GIÁ SÁCH THAM KHẢO ==========");
        if (demSTK == 0) {
            System.out.println("Không có sách tham khảo nào.");
        } else {
            System.out.println("Trung bình cộng đơn giá: " + (tongDonGiaSTK / demSTK));
        }

        // 4. Xuất các sách giáo khoa của nhà xuất bản X
        System.out.println("\nNhập nhà xuất bản X cần tìm: ");
        String x = sc.nextLine();

        System.out.println("\n========== SÁCH GIÁO KHOA CỦA NXB " + x + " ==========");
        boolean timThay = false;
        for (Sach s : danhSachSach) {
            if (s instanceof SachGiaoKhoa && s.nhaXuatBan.equalsIgnoreCase(x)) {
                System.out.println("-----------------------------");
                s.inThongTinSach();
                timThay = true;
            }
        }
        if (!timThay) {
            System.out.println("Không có sách giáo khoa nào của nhà xuất bản " + x);
        }

        sc.close();
    }
}
