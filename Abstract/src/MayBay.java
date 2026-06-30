public class MayBay extends PhuongTien {
    private String loaiNhienLieu;

    public MayBay(String loaiPhuongTien, Hangsx hangsx, String loaiNhienLieu) {
        super(loaiPhuongTien, hangsx);
        this.loaiNhienLieu = loaiNhienLieu;
    }

    @Override
    public double layvantoc() {
        return 500;
    }
    public void catcanh(){
        System.out.println("vuvuuu");
    }
}
