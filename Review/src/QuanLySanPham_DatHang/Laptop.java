package QuanLySanPham_DatHang;

public class Laptop extends Product{
    private String brand;
    private String model;
    private String processor;

    public Laptop(String code, String name, double price, int quantity, String brand, String model, String processor) {
        super(code, name, price, quantity);
        this.brand = brand;
        this.model = model;
        this.processor = processor;
    }

    public Laptop() {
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

    public String getProcessor() {
        return processor;
    }

    public void setProcessor(String processor) {
        this.processor = processor;
    }

    @Override
    public double caculate_total_price() {
        return price*quantity;
    }

    @Override
    public String display() {
        return super.display()
                +"Laptop{" +
                "brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                ", processor='" + processor;
    }
}
