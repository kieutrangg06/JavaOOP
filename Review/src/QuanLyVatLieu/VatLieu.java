package QuanLyVatLieu;

public class VatLieu {
    protected int id;
    protected String ma;

    public VatLieu(int id, String ma) {
        this.id = id;
        this.ma = ma;
    }

    public VatLieu(){}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMa() {
        return ma;
    }

    public void setMa(String ma) {
        this.ma = ma;
    }
}
