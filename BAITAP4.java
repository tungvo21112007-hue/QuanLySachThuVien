import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Scanner;

class Sach {
    private String maSach;
    private int ngayNhap;
    private int thangNhap;
    private int namNhap;
    private double donGia;
    private int soLuong;
    private String nhaXuatBan;

    public Sach() {
    }

    public Sach(String maSach, int ngayNhap, int thangNhap, int namNhap,
                double donGia, int soLuong, String nhaXuatBan) {
        this.maSach = maSach;
        this.ngayNhap = ngayNhap;
        this.thangNhap = thangNhap;
        this.namNhap = namNhap;
        this.donGia = donGia;
        this.soLuong = soLuong;
        this.nhaXuatBan = nhaXuatBan;
    }

    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) {
        this.maSach = maSach;
    }

    public int getNgayNhap() {
        return ngayNhap;
    }

    public void setNgayNhap(int ngayNhap) {
        this.ngayNhap = ngayNhap;
    }

    public int getThangNhap() {
        return thangNhap;
    }

    public void setThangNhap(int thangNhap) {
        this.thangNhap = thangNhap;
    }

    public int getNamNhap() {
        return namNhap;
    }

    public void setNamNhap(int namNhap) {
        this.namNhap = namNhap;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }

    public void setNhaXuatBan(String nhaXuatBan) {
        this.nhaXuatBan = nhaXuatBan;
    }

    public double thanhTien() {
        return 0;
    }

    public void hienThi() {
        System.out.printf("%-10s | %02d/%02d/%04d | %12.0f | %-8d | %-15s",
                maSach, ngayNhap, thangNhap, namNhap, donGia, soLuong, nhaXuatBan);
    }
}

class SachGiaoKhoa extends Sach {
    private String tinhTrang;

    public SachGiaoKhoa() {
    }

    public SachGiaoKhoa(String maSach, int ngayNhap, int thangNhap, int namNhap,
                        double donGia, int soLuong, String nhaXuatBan, String tinhTrang) {
        super(maSach, ngayNhap, thangNhap, namNhap, donGia, soLuong, nhaXuatBan);
        this.tinhTrang = tinhTrang;
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) {
        this.tinhTrang = tinhTrang;
    }

    @Override
    public double thanhTien() {
        if (tinhTrang.equalsIgnoreCase("moi")) {
            return getSoLuong() * getDonGia();
        }
        return getSoLuong() * getDonGia() * 0.5;
    }

    @Override
    public void hienThi() {
        super.hienThi();
        System.out.printf(" | %-8s | %12.0f%n", tinhTrang, thanhTien());
    }
}

class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {
    }

    public SachThamKhao(String maSach, int ngayNhap, int thangNhap, int namNhap,
                        double donGia, int soLuong, String nhaXuatBan, double thue) {
        super(maSach, ngayNhap, thangNhap, namNhap, donGia, soLuong, nhaXuatBan);
        this.thue = thue;
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) {
        this.thue = thue;
    }

    @Override
    public double thanhTien() {
        return getSoLuong() * getDonGia() + thue;
    }

    @Override
    public void hienThi() {
        super.hienThi();
        System.out.printf(" | %12.0f | %12.0f%n", thue, thanhTien());
    }
}

public class BAITAP4 {
    public static void main(String[] args) {
        System.setOut(new java.io.PrintStream(System.out, true, StandardCharsets.UTF_8));
        Scanner sc = new Scanner(System.in, StandardCharsets.UTF_8);
        ArrayList<Sach> danhSach = new ArrayList<>();

        int luaChon;
        do {
            System.out.println();
            System.out.println("========== QUAN LY SACH THU VIEN ==========");
            System.out.println("1. Nhap sach");
            System.out.println("2. Xuat danh sach sach");
            System.out.println("3. Tinh tong thanh tien tung loai sach");
            System.out.println("4. Tinh trung binh cong don gia sach tham khao");
            System.out.println("5. Xuat sach giao khoa cua nha xuat ban X");
            System.out.println("0. Thoat");
            System.out.print("Chon chuc nang: ");
            luaChon = sc.nextInt();
            sc.nextLine();

            switch (luaChon) {
                case 1:
                    nhapDanhSach(sc, danhSach);
                    break;
                case 2:
                    xuatDanhSach(danhSach);
                    break;
                case 3:
                    tinhTongThanhTien(danhSach);
                    break;
                case 4:
                    tinhTrungBinhDonGia(danhSach);
                    break;
                case 5:
                    xuatSachGiaoKhoaNXB_X(sc, danhSach);
                    break;
                case 0:
                    System.out.println("Da thoat chuong trinh.");
                    break;
                default:
                    System.out.println("Lua chon khong hop le.");
            }
        } while (luaChon != 0);

        sc.close();
    }

    private static void nhapDanhSach(Scanner sc, ArrayList<Sach> danhSach) {
        int soLuongSach;
        do {
            System.out.print("Nhap so luong sach can them: ");
            soLuongSach = sc.nextInt();
            sc.nextLine();
            if (soLuongSach < 0) {
                System.out.println("So luong sach phai lon hon hoac bang 0.");
            }
        } while (soLuongSach < 0);

        for (int i = 0; i < soLuongSach; i++) {
            System.out.println("\n--- Sach thu " + (i + 1) + " ---");
            System.out.println("1. Sach giao khoa");
            System.out.println("2. Sach tham khao");
            System.out.print("Chon loai sach: ");
            int loai = sc.nextInt();
            sc.nextLine();

            System.out.print("Nhap ma sach: ");
            String maSach = sc.nextLine();

            int ngay;
            int thang;
            int nam;
            do {
                System.out.print("Nhap ngay: ");
                ngay = sc.nextInt();
                System.out.print("Nhap thang: ");
                thang = sc.nextInt();
                System.out.print("Nhap nam: ");
                nam = sc.nextInt();
                sc.nextLine();

                if (!ngayHopLe(ngay, thang, nam)) {
                    System.out.println("Ngay nhap khong hop le, vui long nhap lai.");
                }
            } while (!ngayHopLe(ngay, thang, nam));

            double donGia;
            do {
                System.out.print("Nhap don gia: ");
                donGia = sc.nextDouble();
                sc.nextLine();
                if (donGia < 0) {
                    System.out.println("Don gia phai lon hon hoac bang 0.");
                }
            } while (donGia < 0);

            int soLuong;
            do {
                System.out.print("Nhap so luong: ");
                soLuong = sc.nextInt();
                sc.nextLine();
                if (soLuong < 0) {
                    System.out.println("So luong phai lon hon hoac bang 0.");
                }
            } while (soLuong < 0);

            System.out.print("Nhap nha xuat ban: ");
            String nhaXuatBan = sc.nextLine();

            if (loai == 1) {
                String tinhTrang;
                do {
                    System.out.print("Nhap tinh trang (moi/cu): ");
                    tinhTrang = sc.nextLine().trim();
                    if (!tinhTrang.equalsIgnoreCase("moi")
                            && !tinhTrang.equalsIgnoreCase("cu")) {
                        System.out.println("Tinh trang chi duoc nhap \"moi\" hoac \"cu\".");
                    }
                } while (!tinhTrang.equalsIgnoreCase("moi")
                        && !tinhTrang.equalsIgnoreCase("cu"));

                danhSach.add(new SachGiaoKhoa(maSach, ngay, thang, nam, donGia,
                        soLuong, nhaXuatBan, tinhTrang));
            } else if (loai == 2) {
                double thue;
                do {
                    System.out.print("Nhap thue: ");
                    thue = sc.nextDouble();
                    sc.nextLine();
                    if (thue < 0) {
                        System.out.println("Thue phai lon hon hoac bang 0.");
                    }
                } while (thue < 0);

                danhSach.add(new SachThamKhao(maSach, ngay, thang, nam, donGia,
                        soLuong, nhaXuatBan, thue));
            } else {
                System.out.println("Loai sach khong hop le. Sach nay khong duoc them.");
            }
        }
    }

    private static boolean ngayHopLe(int ngay, int thang, int nam) {
        if (nam < 1 || thang < 1 || thang > 12 || ngay < 1) {
            return false;
        }

        int ngayTrongThang;
        switch (thang) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                ngayTrongThang = 31;
                break;
            case 4:
            case 6:
            case 9:
            case 11:
                ngayTrongThang = 30;
                break;
            default:
                ngayTrongThang = 28;
                if (nam % 400 == 0 || (nam % 4 == 0 && nam % 100 != 0)) {
                    ngayTrongThang = 29;
                }
        }
        return ngay <= ngayTrongThang;
    }

    private static void xuatDanhSach(ArrayList<Sach> danhSach) {
        if (danhSach.isEmpty()) {
            System.out.println("Danh sach sach dang trong.");
            return;
        }

        System.out.println("\n=== DANH SACH SACH GIAO KHOA ===");
        System.out.printf("%-10s | %-10s | %12s | %-8s | %-15s | %-8s | %12s%n",
                "Ma sach", "Ngay nhap", "Don gia", "So luong", "NXB", "Tinh trang", "Thanh tien");
        boolean coSachGiaoKhoa = false;
        for (Sach sach : danhSach) {
            if (sach instanceof SachGiaoKhoa) {
                sach.hienThi();
                coSachGiaoKhoa = true;
            }
        }
        if (!coSachGiaoKhoa) {
            System.out.println("Khong co sach giao khoa.");
        }

        System.out.println("\n=== DANH SACH SACH THAM KHAO ===");
        System.out.printf("%-10s | %-10s | %12s | %-8s | %-15s | %12s | %12s%n",
                "Ma sach", "Ngay nhap", "Don gia", "So luong", "NXB", "Thue", "Thanh tien");
        boolean coSachThamKhao = false;
        for (Sach sach : danhSach) {
            if (sach instanceof SachThamKhao) {
                sach.hienThi();
                coSachThamKhao = true;
            }
        }
        if (!coSachThamKhao) {
            System.out.println("Khong co sach tham khao.");
        }
    }

    private static void tinhTongThanhTien(ArrayList<Sach> danhSach) {
        double tongGiaoKhoa = 0;
        double tongThamKhao = 0;

        for (Sach sach : danhSach) {
            if (sach instanceof SachGiaoKhoa) {
                tongGiaoKhoa += sach.thanhTien();
            } else if (sach instanceof SachThamKhao) {
                tongThamKhao += sach.thanhTien();
            }
        }

        System.out.printf("Tong thanh tien sach giao khoa: %,.0f VND%n", tongGiaoKhoa);
        System.out.printf("Tong thanh tien sach tham khao: %,.0f VND%n", tongThamKhao);
    }

    private static void tinhTrungBinhDonGia(ArrayList<Sach> danhSach) {
        double tongDonGia = 0;
        int dem = 0;

        for (Sach sach : danhSach) {
            if (sach instanceof SachThamKhao) {
                tongDonGia += sach.getDonGia();
                dem++;
            }
        }

        if (dem == 0) {
            System.out.println("Khong co sach tham khao de tinh trung binh.");
        } else {
            System.out.printf("Trung binh cong don gia sach tham khao: %,.2f VND%n",
                    tongDonGia / dem);
        }
    }

    private static void xuatSachGiaoKhoaNXB_X(Scanner sc, ArrayList<Sach> danhSach) {
        System.out.print("Nhap nha xuat ban can tim: ");
        String nhaXuatBan = sc.nextLine();
        boolean timThay = false;

        System.out.println("\n=== SACH GIAO KHOA CUA NHA XUAT BAN \"" + nhaXuatBan + "\" ===");
        for (Sach sach : danhSach) {
            if (sach instanceof SachGiaoKhoa
                    && sach.getNhaXuatBan().equalsIgnoreCase(nhaXuatBan)) {
                sach.hienThi();
                timThay = true;
            }
        }

        if (!timThay) {
            System.out.println("Khong tim thay sach giao khoa cua nha xuat ban nay.");
        }
    }
}
