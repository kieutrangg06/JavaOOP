package QuanLySach;

public class SachTieuThuyet extends Sach{
    private int soTrang;
    public String theLoai;
    private double rating;

    public SachTieuThuyet(String maSach, String tieuDe, String tacGia, int nxb, int soTrang, String theLoai, double rating) {
        super(maSach, tieuDe, tacGia, nxb);
        this.soTrang = soTrang;
        this.theLoai = theLoai;
        this.rating = rating;
    }

    public SachTieuThuyet() {
        super();
    }

    public int getSoTrang() {
        return soTrang;
    }

    public void setSoTrang(int soTrang) {
        this.soTrang = soTrang;
    }

    public String getTheLoai() {
        return theLoai;
    }

    public void setTheLoai(String theLoai) {
        this.theLoai = theLoai;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    @Override
    public double thanhTien() {
        return (soTrang*500)+0.01*rating*(soTrang*500);
    }

    @Override
    public String _str_() {
        return super._str_()
                +"SachTieuThuyet{" +
                "soTrang=" + soTrang +
                ", theLoai='" + theLoai + '\'' +
                ", rating=" + rating +
                '}';
    }
}
