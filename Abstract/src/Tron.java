public class Tron extends Hinh{
    private double r;

    public Tron(ToaDo toado, double r) {
        super(toado);
        this.r = r;
    }

    @Override
    public double tinhDienTich() {
        return Math.PI*Math.pow(r,2);
    }

}
