package bai2;
import java.util.Arrays;

public class tét {
        public static int[] reverse(int[] x) {
            int[] reverse = new int[x.length];
            int index = 0;
            for (int i = x.length - 1; i >= 0; i--) {
                reverse[index] = x[i];
                index++;
            }
            return reverse;
        }
        public static void main(String[] args) {
            int[] x = {1, 5, 9, 3, 6, 8, 10};
            int[] reversedArray = reverse(x);
            System.out.println("Reversed array: " + Arrays.toString(reversedArray));
        }
}
