package VKU;

public class caculateArea {
    public int area(int length, int width){
        return (length*width)/2;
    }
    public double area(double r){
        return Math.pow(r,2)*Math.PI;
    }
    public float area(float side){
        return (float) Math.pow(side,2);
    }
}
