import java.util.Scanner;
public class bSubSeqA {
    public static void main(String[] args) {
        Scanner inScan = new Scanner(System.in);

        int a = inScan.nextInt();
        int b = inScan.nextInt();

        int[] arrA =  new int[a];
        int[] arrB =  new int[b];
        int count = 0;

        for (int i = 0; i < a; i++) {
            arrA[i] = inScan.nextInt();
        }
        for (int i = 0; i < b; i++) {
            arrB[i] = inScan.nextInt();
        }

        int j = 0;
        for (int i = 0; i < a; i++) {
            if (arrB[j] == arrA[i]) {
                count++;
                j++;
            }
        }

    }

}
