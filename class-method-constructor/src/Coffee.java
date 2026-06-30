public class Coffee {
    private String coffeeName;
    private double moneyKg;
    private double weigh;

    public Coffee(String coffeeName, double moneyKg, double weigh) {
        this.coffeeName = coffeeName;
        this.moneyKg = moneyKg;
        this.weigh = weigh;
    }

    public double Bill(){
        return this.moneyKg*this.weigh;
    }
    public void Bill2(){
        System.out.println(moneyKg*weigh);
    }
    public boolean text(double kg){
        return this.weigh>kg;
    }
    public double discount(double x){
        if (this.Bill()>500000) {
            return this.Bill() * x;
        }
        else
            return 0;
    }
    public double sumMoney(double x){
        return this.Bill()-this.discount(x);
    }
}
