public class SinhVien {
    //Khai bao bien:
    private String hovaten;
    private double diem;

    //Constructor mac dinh:
//    public SinhVien(){
//        hovaten="Le Thi Kieu Trang";
//        diem= 10.0;
//    }

    //Constructor co doi so:
    public SinhVien(String hovaten, double diem) {
        this.hovaten = hovaten;
        this.diem = diem;
    }

    //Khai bao phuong thuc (method)
    //Ko co kieu tra ve:
    public void hienThithongTin(){
        System.out.println(hovaten);
        System.out.println(diem);
    }
    //Co kieu tra ve:
    public double dtb(double toan, double van){
        return (toan+van)/2;
    }
    //Dac biet:

    @Override
    public String toString() {
        return "SinhVien{" +
                "hovaten='" + hovaten + '\'' +
                ", diem=" + diem +
                '}';
    }

    //get&set:
    public String getHovaten() {
        return hovaten;
    }

    public double getDiem() {
        return diem;
    }

    public void setHovaten(String hovaten) {
        this.hovaten = hovaten;
    }

    public void setDiem(double diem) {
        this.diem = diem;
    }
}
