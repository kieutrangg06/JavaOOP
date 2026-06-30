public abstract class PhuongTien {
    private String loaiPhuongTien;
    private Hangsx hangsx;

    public PhuongTien(String loaiPhuongTien, Hangsx hangsx) {
        this.loaiPhuongTien = loaiPhuongTien;
        this.hangsx = hangsx;
    }
    public String layHangsx(){
        return this.hangsx.getTenHangsx();
    }
    public void batDau(){
        System.out.println("go");
    }
    public void tangToc(){
        System.out.println("gogo");
    }
    public void dungLai(){
        System.out.println("stop");
    }
    public abstract double layvantoc();

}
