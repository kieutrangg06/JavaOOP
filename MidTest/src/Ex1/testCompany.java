package Ex1;

public class testCompany {
    public static void main(String[] args) {
        Company company=new Company();
        company.Input();;
        System.out.println("Benefit="+company.caculateBenefit());
        System.out.println(company.DispalyInfo());
    }
}
