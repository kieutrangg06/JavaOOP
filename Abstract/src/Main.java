public class Main {
    public static void main(String[] args) {
        Hcn h1 = new Hcn(new ToaDo(3, 9), 5, 7);

        ToaDo td2 = new ToaDo(3.5, 9.6);
        Tron h2 = new Tron(td2, 5);

        Diem h3 = new Diem(td2);

        System.out.println(h1.tinhDienTich());
        System.out.println(h2.tinhDienTich());
        System.out.println(h3.tinhDienTich());
    }
}