import java.util.Scanner;
public class mirrArr {
    public static void main(String[] args) {
        Scanner inScan = new Scanner(System.in);
        int freq =  inScan.nextInt();
        int rng = inScan.nextInt();

        for (int i = 0; i < freq; i++) {
            int[]  arr = new int[rng];
            for (int j = 0; j < rng; j++) {
                arr[j] = inScan.nextInt();
            }
            for (int j = rng - 1; j >= 0; j--) {
                System.out.print(arr[j] + " ");
            }
            System.out.println();
        }
    }
}
