package QuanLyVatLieu;

public class XiMang extends VatLieu{
    private int soLuong;
    private double donGia;

    public XiMang(int id, String ma, int soLuong, double donGia) {
        super(id, ma);
        this.soLuong = soLuong;
        this.donGia = donGia;
    }

    public XiMang() {
        super();
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    public double tinhTongTien(){
        return soLuong*donGia;
    }
}
