package b2;

public class myMath {
    public int Min(int a, int b){
        if(a<b){
            return a;
        }
        else
            return b;
    }

    public double Min(double a,double b){
        if(a<b){
            return a;
        }
        else
            return b;
    }
    public int tong(int a,int b){
        return a+b;
    }
    public double tong(double arr[]){
        double sum=0;
        for (int i=0;i<=arr.length;i++){
            sum+=arr[i];
        }
        return sum;
    }
}
