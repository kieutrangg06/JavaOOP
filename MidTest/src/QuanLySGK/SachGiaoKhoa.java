package QuanLySGK;

public class SachGiaoKhoa extends Sach{
    private String tinhTrang;

    public SachGiaoKhoa() {
        this.tinhTrang = " ";
    }

    public SachGiaoKhoa(String maSach, String ngayNhap, double donGia, int soLuong, String tinhTrang) {
        super(maSach, ngayNhap, donGia, soLuong);
        this.tinhTrang = tinhTrang;
    }
    double thanhTien = 0;
    public double TinhTienSach(){
        if (tinhTrang.equals("moi")){
            thanhTien= soLuong*donGia;
        }
        else if (tinhTrang.equals("cu")){
            thanhTien=soLuong*donGia*0.5;
        }
        return thanhTien;
    }

    @Override
    public String HienThi() {
        TinhTienSach();
        return super.HienThi()+
                "SachGiaoKhoa{" +
                "tinhTrang='" + tinhTrang + '\'' +
                ", maSach='" + maSach + '\'' +
                ", thanhTien=" + thanhTien +
                '}';
    }
}
