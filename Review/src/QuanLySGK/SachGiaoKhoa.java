package QuanLySGK;

public class SachGiaoKhoa extends Sach{
    private String tinhTrang;
    public SachGiaoKhoa(String maSach, String ngayNhap, double donGia, int soLuong, String tinhTrang) {
        super(maSach, ngayNhap, donGia, soLuong);
        this.tinhTrang = tinhTrang;
    }

    public SachGiaoKhoa() {
        super();
        this.tinhTrang = " ";
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) {
        this.tinhTrang = tinhTrang;
    }

    public double tinhTien(){
        double thanhTien=0;
        if(tinhTrang.equals("cu")){
            thanhTien=soLuong*donGia*0.5;
        }
        if (tinhTrang.equals("moi")){
            thanhTien=soLuong*donGia;
        }
        return thanhTien;
    }

    @Override
    public String HienThi() {
        return super.HienThi()
                +"SachGiaoKhoa{" +
                "tinhTrang='" + tinhTrang + '\'' +
                '}';
    }

}
