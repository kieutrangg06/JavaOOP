package b2;

public class test {
    public static void main(String[] args) {
        myMath math=new myMath();
        System.out.println(math.Min(5,9));
        System.out.println(math.Min(9.6,8.5));
        System.out.println(math.tong(6,9));
        double arr[]=new double[]{1,5,7};
        System.out.println(math.tong(arr));

    }
}
