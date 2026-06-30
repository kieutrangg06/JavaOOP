import java.util.Scanner;

public class tuhoc {
    public static void main(String[] args) {
        Scanner key = new Scanner(System.in);
                                                        ///If else
//        System.out.println("Nhap diem:");
//        float a= key.nextFloat();
//        if(a>=5)
//            System.out.println("OK");
//        else
//            System.out.println("NO");

                                                        ///Toan tu ba ngoi:
//        System.out.println("Nhap so:");
//        int b= key.nextInt();
//        String ketqua=b%2==0?"Chan":"Le";
//        System.out.println("kq"+ketqua);

//        System.out.println("Nhap diem:");
//        float a= key.nextFloat();
//        String hocluc=(a>=8)?"Gioi":((a<8 && a>=6.5)?"kha":((a<6.5 && a>=5)?"Trung binh":"Yeu"));
//        System.out.println("Hoc luc"+hocluc);

                                                        ///Switch case:
        //B1:
//        System.out.println("Nhap so:");
//        int a=key.nextInt();
//        int du=a%2;
//        switch (du) {
//            case 0:
//                System.out.println("Chan" + du);
//                break;
//            default:
//                System.out.println("le");
//        }

        //B2:
//        System.out.println("Nhap thang:");
//        int thang= key.nextInt();
//        switch (thang){
//            case 1:
//            case 3:
//            case 5:
//            case 7:
//            case 8:
//            case 10:
//            case 12:
//                System.out.println("31ngay");
//                break;
//            case 2:
//                System.out.println("28/29");
//                break;
//            case 4:
//            case 6:
//            case 9:
//            case 11:
//                System.out.println("30ngay");
//            default:
//                System.out.println("error");
//                break;
//        }

        //B3:
//        System.out.println("Lua chon:");
//        int a= key.nextInt();
//        switch (a){
//            case 1:
//                System.out.println("A");
//                break;
//            case 2:
//                System.out.println("B");
//                break;
//            default:
//                System.out.println("error");
//                break;
//        }
                                                        ///Vong lap While:
        //B1:
//        System.out.println("Nhap x:");
//        int x= key.nextInt();
//        System.out.println("Nhap n:");
//        int n=key.nextInt();
//        while (x<=n){
//            x++;
//            System.out.println("x="+x);
//        }

        //B2:
//        System.out.println("Nhap n:");
//        int n= key.nextInt();
//        while (n<1 ||  n>99){
//            System.out.println("Nhap lai:");
//            n=key.nextInt();
//        }

        //B3: do while
//        int a=1, sum=0;
//        do{
//            a++;
//            sum+=a;
//        }
//        while (a<=5);
//        System.out.println("Tong="+sum);

                                                        ///Vong lap For:
        //B1:
//        for (int a=0; a<=10;a=a+2){
//            System.out.println("a="+a);
//        }

        //B2:
//        int sum=0;
//        for (int a=0; a<=10;a=a+2){
//            sum+=a;
//        }
//        System.out.println("Tong="+sum);

        ///break, continue:
        //B1:Tinh tong 0-n:
//        int sum=0;
//        for(int n=0; n<=5; n+=1){
//            if (n==3)
//                continue;
//            else
//                sum+=n;
//        }
//        System.out.println("sum="+sum);

                                                        ///Ôn tập:
        //B1:Tính giai thừa n(for, while)
//        System.out.println("Nhap n:");
//        int n= key.nextInt();
//        int gt=1;
//        for (int i=1;i<=n;i++) {
//            gt = gt * i;
//        }
//        System.out.println("n!="+gt);

//        System.out.println("Nhap n:");
//        int n= key.nextInt();
//        int gt=1;
//        int i=1;
//        while (i<=n){
//            i++;
//            gt*=i;
//        }
//        System.out.println("n!="+gt);

        //B2:
//         int n, sum = 0;
//         do {
//             System.out.println("Nhap n:");
//             n = key.nextInt();
//             if (n % 2 != 0) {
//                 System.out.println("Nhap lai");
//             }
//         }
//         while (n % 2 != 0);
//             for (int i = 0; i <= n; i++) {
//                 sum += i;
//         }
//                System.out.println("Tong = " + sum);

        //B3:
//        System.out.println("Nhap n:");
//        int n = key.nextInt();
//        int sum = 0;
//        if (n%2!=0) {
//            for (int i = 1; i <= n; i += 2) {
//                if (i == 3)
//                  continue;
//                else
//                  sum += i;
//            }
//            System.out.println("Tong="+sum);
//        }
//        else
//            System.out.println("SAI");

        //B4:
//        System.out.println("nhap n:");
//        int n= key.nextInt();
//        for (int i=10; i<=n; i++){
//            if (i%3==0)
//                System.out.println("KQ:"+i);
//        }

        //B5:
//        System.out.println("Nhap n:");
//        int n= key.nextInt();
//        int gt=1, sum=0;
//        for (int i=1; i<=n; i++){
//            gt*=i;
//            sum+=gt;
//        }
//        System.out.println("tong="+sum);

        //B6:
//        System.out.println("Nhap n:");
//        int n= key.nextInt();
//        int sum=0;
//        for (int i=1; i<n; i++ ) {
//            if (n % i == 0)
//                sum += i;
//        }
//        if(sum==n)
//            System.out.println("OK");
//        else
//            System.out.println("No");

                                                        ///Lồng for: để ghi chữ, vẽ hình
//        for (int i=1; i<=7; i++){
//            for (int j=1; j<=7; j++){
//                if (j==4 || i==1)
////                System.out.print(i+""+j+"\t");
//                System.out.print("*"+"\t");
//                else
//                    System.out.print(" "+"\t");
//            }
//            System.out.println("");
//        }


    }
}


