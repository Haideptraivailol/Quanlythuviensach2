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
            System.out.println("0. Thoat");
            chon = nhapSoNguyen("Chon: ");

            switch (chon) {
                case 1:
                    themSach();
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
                case 0:
                    System.out.println("Tam biet!");
                    break;
                default:
                    System.out.println("Lua chon khong hop le.");
            }
        } while (chon != 0);
    }

    static void themSach() {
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
            dsSach.them(new SachGiaoKhoa(ma, ten, gia, sl, tinhTrang == 1));
        } else {
            double thue = nhapSoThuc("Thue: ");
            dsSach.them(new SachThamKhao(ma, ten, gia, sl, thue));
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