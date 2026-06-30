package QuanLySanPham_DatHang;

public class MobilePhone extends Product{
    private String brand;
    private String model;
    private double screen_size;

    public MobilePhone(String code, String name, double price, int quantity, String brand, String model, double screen_size) {
        super(code, name, price, quantity);
        this.brand = brand;
        this.model = model;
        this.screen_size = screen_size;
    }

    public MobilePhone() {
        super();
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public double getScreen_size() {
        return screen_size;
    }

    public void setScreen_size(double screen_size) {
        this.screen_size = screen_size;
    }

    @Override
    public double caculate_total_price() {
        return price*quantity;
    }

    @Override
    public String display() {
        return super.toString()
                +"MobilePhone{" +
                "brand='" + brand + '\'' +
                ", mauMa='" + model + '\'' +
                ", screen_size=" + screen_size;
    }

}
