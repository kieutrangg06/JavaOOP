package model;

public class CounterModel { //Luu gia tri
    //Khai bao bien value
    private int value;

    //Ham khoi ao bien, gtri dau=0
    public CounterModel() {
        this.value = 0;
    }

    //Ham lay gtri bien
    public int getValue() {
        return value;
    }

    //Ham gan gtri bien
    public void setValue(int value) {
        this.value = value;
    }

    //Ham tang
    public void increse(){
        this.value++;
    }

    //Ham giam
    public void decrese(){
        this.value--;
    }

    //Ham reset ve 0
    public void reset(){
        this.value=0;
    }
}
