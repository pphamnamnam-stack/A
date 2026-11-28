import java.time.LocalDate;

// Lớp con 2: giảng viên thỉnh giảng
public class GiangVienThinhGiang extends GiangVien {
    private int soGioDay;
    private double donGiaGio;

    public GiangVienThinhGiang() {
        super();
    }

    public GiangVienThinhGiang(String maGV, String hoTen, String sdt, String email, LocalDate ngaySinh,
                               boolean gioiTinh, String diaChi, String khoa, String hocVi,
                               int soGioDay, double donGiaGio) {
        super(maGV, hoTen, sdt, email, ngaySinh, gioiTinh, diaChi, khoa, hocVi);
        this.soGioDay = soGioDay;
        this.donGiaGio = donGiaGio;
    }

    public int getSoGioDay() { return soGioDay; }
    public void setSoGioDay(int soGioDay) { this.soGioDay = soGioDay; }

    public double getDonGiaGio() { return donGiaGio; }
    public void setDonGiaGio(double donGiaGio) { this.donGiaGio = donGiaGio; }

    // Thù lao = số giờ dạy × đơn giá một giờ
    @Override
    public double tinhLuong() {
        return soGioDay * donGiaGio;
    }

    @Override
    public String hienThiThongTin() {
        return "[Thỉnh giảng] " + super.hienThiThongTin()
                + " | Số giờ dạy: " + soGioDay
                + " | Đơn giá: " + String.format("%,.0f", donGiaGio)
                + " | Thù lao: " + String.format("%,.0f", tinhLuong());
    }
}