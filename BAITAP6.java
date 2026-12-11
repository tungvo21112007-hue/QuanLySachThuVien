import java.util.ArrayList;
import java.util.List;

interface IThanhTien {
    double tinhThanhTien();
}

abstract class Sach implements IThanhTien {
    protected String maSach;
    protected double donGia;

    Sach(String maSach, double donGia) {
        this.maSach = maSach;
        this.donGia = donGia;
    }
}

class SachGiaoKhoa extends Sach {
    private boolean moi;

    SachGiaoKhoa(String ma, double gia, boolean moi) {
        super(ma, gia);
        this.moi = moi;
    }

    @Override
    public double tinhThanhTien() {
        return moi ? donGia : donGia * 0.5;
    }
}

class SachThamKhao extends Sach {
    private double thue;

    SachThamKhao(String ma, double gia, double thue) {
        super(ma, gia);
        this.thue = thue;
    }

    @Override
    public double tinhThanhTien() {
        return donGia + thue;
    }
}

public class BAITAP6 {
    public static void main(String[] args) {
        List<Sach> thuVien = new ArrayList<>();
        thuVien.add(new SachGiaoKhoa("GK01", 100000, true));
        thuVien.add(new SachGiaoKhoa("GK02", 80000, false));
        thuVien.add(new SachThamKhao("TK01", 120000, 10000));

        double tong = thuVien.stream()
                .mapToDouble(Sach::tinhThanhTien)
                .sum();

        System.out.println("Tổng tiền: " + tong);
    }
}
