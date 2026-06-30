import java.util.Objects;

public class Book {
    private String Bname;
    private double cost;
    private int year;
    private Author author;

    public Book(String bname, double cost, int year, Author author) {
        Bname = bname;
        this.cost = cost;
        this.year = year;
        this.author = author;
    }

    public String getBname() {
        return Bname;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Book book)) return false;
        return year == book.year;
    }
    public double caculateMoney(double x){
        return this.cost-this.cost*x;
    }

}
