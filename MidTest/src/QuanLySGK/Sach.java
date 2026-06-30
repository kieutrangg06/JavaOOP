package QuanLySGK;

public class Sach {
    protected String maSach;
    protected String ngayNhap;
    protected double donGia;
    protected int soLuong;
    public Sach() {
        this.maSach = " ";
        this.ngayNhap = " ";
        this.donGia = 0.0;
        this.soLuong = 0;
    }

    public Sach(String maSach, String ngayNhap, double donGia, int soLuong) {
        this.maSach = maSach;
        this.ngayNhap = ngayNhap;
        this.donGia = donGia;
        this.soLuong = soLuong;
    }

    public String HienThi() {
        return "Sach{" +
                "maSach='" + maSach + '\'' +
                ", ngayNhap='" + ngayNhap + '\'' +
                ", donGia=" + donGia +
                ", soLuong=" + soLuong +
                '}';
    }

    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) {
        this.maSach = maSach;
    }
}
