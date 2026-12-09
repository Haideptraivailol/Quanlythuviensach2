import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static DSSach dsSach = new DSSach();

    public static void main(String[] args) {
        int chon;
        do {
            System.out.println("\n===== QUAN LY SACH THU VIEN =====");
            System.out.println("1. Them sach");
            System.out.println("2. Xoa sach");
            System.out.println("3. Cap nhat sach");
            System.out.println("4. Hien thi danh sach");
            System.out.println("5. Thong ke theo loai");
            System.out.println("6. Tinh tong tien");
            System.out.println("7. Them sach mau (tao san)");
            System.out.println("8. Xuat chi tiet (upcasting/downcasting)");
            System.out.println("0. Thoat");
            chon = nhapSoNguyen("Chon: ");

            switch (chon) {
                case 1:
                    nhapSach();
                    break;
                case 2:
                    boolean daXoa = dsSach.xoa(nhapChuoi("Ma sach can xoa: "));
                    System.out.println(daXoa ? "Da xoa." : "Khong tim thay.");
                    break;
                case 3:
                    capNhatSach();
                    break;
                case 4:
                    dsSach.hienThi();
                    break;
                case 5:
                    dsSach.thongKe();
                    break;
                case 6:
                    System.out.printf("Tong tien tat ca sach: %.0f%n", dsSach.tongTien());
                    break;
                case 7:
                    // Dùng themSach(Sach) với đối tượng đã tạo sẵn
                    Sach mau = new SachGiaoKhoa("MAU01", "Sach mau", 25000, 2, true);
                    System.out.println(dsSach.themSach(mau) ? "Da them." : "Ma sach da ton tai.");
                    break;
                case 8:
                    dsSach.xuatChiTiet();
                    break;
                case 0:
                    System.out.println("Tam biet!");
                    break;
                default:
                    System.out.println("Lua chon khong hop le.");
            }
        } while (chon != 0);
    }

    static void nhapSach() {
        int loai = nhapSoNguyen("Loai (1: Giao khoa, 2: Tham khao): ");
        if (loai != 1 && loai != 2) {
            System.out.println("Loai sach khong hop le.");
            return;
        }
        String ma = nhapChuoi("Ma sach: ");
        if (dsSach.timSach(ma) != null) {
            System.out.println("Ma sach da ton tai.");
            return;
        }
        String ten = nhapChuoi("Ten sach: ");
        double gia = nhapSoThuc("Don gia: ");
        int sl = nhapSoNguyen("So luong: ");

        if (loai == 1) {
            int tinhTrang = nhapSoNguyen("Tinh trang (1: moi, 0: cu): ");
            while (tinhTrang > 1) {
                tinhTrang = nhapSoNguyen("Chi nhap 1 hoac 0: ");
            }
            dsSach.themSach(ma, ten, gia, sl, tinhTrang == 1);
        } else {
            double thue = nhapSoThuc("Thue: ");
            dsSach.themSach(ma, ten, gia, sl, thue);
        }
        System.out.println("Da them.");
    }

    static void capNhatSach() {
        String ma = nhapChuoi("Ma sach can cap nhat: ");
        if (dsSach.timSach(ma) == null) {
            System.out.println("Khong tim thay.");
            return;
        }
        String ten = nhapChuoi("Ten moi: ");
        double gia = nhapSoThuc("Don gia moi: ");
        int sl = nhapSoNguyen("So luong moi: ");
        dsSach.capNhat(ma, ten, gia, sl);
        System.out.println("Da cap nhat.");
    }

    // Các hàm nhập: nhập sai thì bắt nhập lại
    static String nhapChuoi(String thongBao) {
        String s;
        do {
            System.out.print(thongBao);
            s = sc.nextLine().trim();
        } while (s.isEmpty());
        return s;
    }

    static int nhapSoNguyen(String thongBao) {
        while (true) {
            try {
                int x = Integer.parseInt(nhapChuoi(thongBao));
                if (x >= 0) {
                    return x;
                }
            } catch (NumberFormatException e) {
                // bỏ qua, in thông báo bên dưới
            }
            System.out.println("Vui long nhap so nguyen khong am.");
        }
    }

    static double nhapSoThuc(String thongBao) {
        while (true) {
            try {
                double x = Double.parseDouble(nhapChuoi(thongBao));
                if (x >= 0) {
                    return x;
                }
            } catch (NumberFormatException e) {
                // bỏ qua, in thông báo bên dưới
            }
            System.out.println("Vui long nhap so khong am.");
        }
    }
}