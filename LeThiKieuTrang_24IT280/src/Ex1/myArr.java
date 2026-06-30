package Ex1;

import java.util.Arrays;
import java.util.Scanner;

public class myArr {
        public static void main(String[] args) {
            Scanner key = new Scanner(System.in);

        System.out.println("Enter size:");
        int n= key.nextInt();
        int [] arr=new int[n];
        for (int i=0; i<n; i++){
            System.out.println("Arr["+(i+1)+"]=");
            arr[i]=key.nextInt();
        }
        System.out.println("Array:" +Arrays.toString(arr));

        for (int i=0,j=arr.length-1;i<j;i++,j--){
            int dao=arr[i];
            arr[i]=arr[j];
            arr[j]=dao;
            System.out.println("Array after reverse:"+Arrays.toString(arr));
        }

        }
}
