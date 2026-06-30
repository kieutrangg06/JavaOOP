package QuanLySanPham_DatHang;

public class DestopComputer extends Product{
    private String brand;
    private String model;
    private double ram_size;

    public DestopComputer(String code, String name, double price, int quantity, String brand, String model, double ram_size) {
        super(code, name, price, quantity);
        this.brand = brand;
        this.model = model;
        this.ram_size = ram_size;
    }

    public DestopComputer() {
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

    public double getRam_size() {
        return ram_size;
    }

    public void setRam_size(double ram_size) {
        this.ram_size = ram_size;
    }

    @Override
    public double caculate_total_price() {
        return price*quantity;
    }

    @Override
    public String display() {
        return super.display()
                +"DestopComputer{" +
                "brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                ", ram_size=" + ram_size;
    }

}
