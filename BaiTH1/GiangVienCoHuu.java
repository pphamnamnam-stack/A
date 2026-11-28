import java.time.LocalDate;

// Lớp con 1: giảng viên cơ hữu
public class GiangVienCoHuu extends GiangVien {
    private double heSoLuong;
    private double phuCap;

    public GiangVienCoHuu() {
        super();
    }

    // Gọi constructor lớp cha bằng super(...)
    public GiangVienCoHuu(String maGV, String hoTen, String sdt, String email, LocalDate ngaySinh,
                          boolean gioiTinh, String diaChi, String khoa, String hocVi,
                          double heSoLuong, double phuCap) {
        super(maGV, hoTen, sdt, email, ngaySinh, gioiTinh, diaChi, khoa, hocVi);
        this.heSoLuong = heSoLuong;
        this.phuCap = phuCap;
    }

    public double getHeSoLuong() { return heSoLuong; }
    public void setHeSoLuong(double heSoLuong) { this.heSoLuong = heSoLuong; }

    public double getPhuCap() { return phuCap; }
    public void setPhuCap(double phuCap) { this.phuCap = phuCap; }

    // Lương = hệ số lương × lương cơ sở + phụ cấp
    @Override
    public double tinhLuong() {
        final double luongCoSo = 2340000;
        return heSoLuong * luongCoSo + phuCap;
    }

    @Override
    public String hienThiThongTin() {
        return "[Cơ hữu] " + super.hienThiThongTin()
                + " | Hệ số lương: " + heSoLuong
                + " | Phụ cấp: " + String.format("%,.0f", phuCap)
                + " | Lương: " + String.format("%,.0f", tinhLuong());
    }
}