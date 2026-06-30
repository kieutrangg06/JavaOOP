public class Main3 {
    public static void main(String[] args) {
        Date date1=new Date(9,12,2006);
        Author author1=new Author("Trang", date1);
        Book book1=new Book("Hoc java", 150000, 2024, author1);

        Date date2=new Date(10,11,2005);
        Author author2=new Author("Nho", date2);
        Book book2=new Book("Hoc C", 123980, 2024, author2);

        System.out.println("Book name:"+book1.getBname());

        System.out.println(book1.equals(book2));

        System.out.println(book1.caculateMoney(0.15));

    }
}
