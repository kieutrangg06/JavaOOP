package QuanLySach;

public class SachGiaoKhoa extends Sach{
    private int soTrang;
    private double phuThu;

    public SachGiaoKhoa(String maSach, String tieuDe, String tacGia, int nxb, int soTrang, double phuThu) {
        super(maSach, tieuDe, tacGia, nxb);
        this.soTrang = soTrang;
        this.phuThu = phuThu;
    }

    public SachGiaoKhoa() {
        super();
    }

    public int getSoTrang() {
        return soTrang;
    }

    public void setSoTrang(int soTrang) {
        this.soTrang = soTrang;
    }

    public double getPhuThu() {
        return phuThu;
    }

    public void setPhuThu(double phuThu) {
        this.phuThu = phuThu;
    }

    @Override
    public double thanhTien() {
        return (soTrang*200)+phuThu;
    }

    @Override
    public String _str_() {
        return super._str_()
                +"SachGiaoKhoa{" +
                "soTrang=" + soTrang +
                ", phuThu=" + phuThu +
                '}';
    }
}
