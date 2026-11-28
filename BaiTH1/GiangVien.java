import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

// Lớp cha
public class GiangVien {
    // Thuộc tính private
    private String maGV;
    private String hoTen;
    private String sdt;
    private String email;
    private LocalDate ngaySinh;
    private boolean gioiTinh;   // true: Nam, false: Nữ
    private String diaChi;
    private String khoa;
    private String hocVi;

    // Constructor không tham số
    public GiangVien() {
    }

    // Constructor đầy đủ tham số
    public GiangVien(String maGV, String hoTen, String sdt, String email, LocalDate ngaySinh,
                     boolean gioiTinh, String diaChi, String khoa, String hocVi) {
        this.maGV = maGV;
        this.hoTen = hoTen;
        this.sdt = sdt;
        this.email = email;
        this.ngaySinh = ngaySinh;
        this.gioiTinh = gioiTinh;
        this.diaChi = diaChi;
        this.khoa = khoa;
        this.hocVi = hocVi;
    }

    // Getter / Setter
    public String getMaGV() { return maGV; }
    public void setMaGV(String maGV) { this.maGV = maGV; }

    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }

    public String getSdt() { return sdt; }
    public void setSdt(String sdt) { this.sdt = sdt; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public LocalDate getNgaySinh() { return ngaySinh; }
    public void setNgaySinh(LocalDate ngaySinh) { this.ngaySinh = ngaySinh; }

    public boolean isGioiTinh() { return gioiTinh; }
    public void setGioiTinh(boolean gioiTinh) { this.gioiTinh = gioiTinh; }

    public String getDiaChi() { return diaChi; }
    public void setDiaChi(String diaChi) { this.diaChi = diaChi; }

    public String getKhoa() { return khoa; }
    public void setKhoa(String khoa) { this.khoa = khoa; }

    public String getHocVi() { return hocVi; }
    public void setHocVi(String hocVi) { this.hocVi = hocVi; }

    // Lớp con sẽ ghi đè (override) phương thức này
    public double tinhLuong() {
        return 0;
    }

    public String hienThiThongTin() {
        String ngay = (ngaySinh == null) ? "" : ngaySinh.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        return "Mã: " + maGV + " | Họ tên: " + hoTen
                + " | Giới tính: " + (gioiTinh ? "Nam" : "Nữ")
                + " | Ngày sinh: " + ngay
                + " | SĐT: " + sdt + " | Email: " + email
                + " | Địa chỉ: " + diaChi + " | Khoa: " + khoa + " | Học vị: " + hocVi;
    }
}