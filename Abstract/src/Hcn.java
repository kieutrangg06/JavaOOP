public class Hcn extends Hinh {
    private double dai, rong;

    public Hcn(ToaDo toado, double dai, double rong) {
        super(toado);
        this.dai = dai;
        this.rong = rong;
    }

    @Override
    public double tinhDienTich() {
        return dai*rong;
    }
}
