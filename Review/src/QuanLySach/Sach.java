package QuanLySach;

public abstract class Sach {
    protected String maSach;
    protected String tieuDe;
    protected String tacGia;
    protected int nxb;

    public Sach(String maSach, String tieuDe, String tacGia, int nxb) {
        this.maSach = maSach;
        this.tieuDe = tieuDe;
        this.tacGia = tacGia;
        this.nxb = nxb;
    }

    public Sach(){}

    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) {
        this.maSach = maSach;
    }

    public String getTieuDe() {
        return tieuDe;
    }

    public void setTieuDe(String tieuDe) {
        this.tieuDe = tieuDe;
    }

    public String getTacGia() {
        return tacGia;
    }

    public void setTacGia(String tacGia) {
        this.tacGia = tacGia;
    }

    public int getNxb() {
        return nxb;
    }

    public void setNxb(int nxb) {
        this.nxb = nxb;
    }

    public abstract double thanhTien();

    public String _str_() {
        return "Sach{" +
                "maSach='" + maSach + '\'' +
                ", tieuDe='" + tieuDe + '\'' +
                ", tacGia='" + tacGia + '\'' +
                ", nxb=" + nxb +
                '}';
    }
}
