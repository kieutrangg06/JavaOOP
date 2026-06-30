import java.util.concurrent.Callable;

public class Main2 {
    public static void main(String[] args) {
        Coffee bill=new Coffee("A", 150000, 4.6);
        System.out.println(bill.Bill());
        bill.Bill();

        Coffee bill2=new Coffee("B", 100000, 15);
        bill2.Bill2();

        System.out.println(bill.text(124));

        System.out.println(bill.discount(0.1));

        System.out.println(bill2.sumMoney(0.1));

    }
}
