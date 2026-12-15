import java.util.Scanner;
public class freqArr {
    public static void main(String[] args) {
        Scanner inScan = new Scanner(System.in);
        int rng = inScan.nextInt();
        int brkpnt = inScan.nextInt();

        int[]  arr = new int[rng];
        int[]  brk = new int[brkpnt+1];

        for (int i = 0; i < rng; i++) {
            arr[i] = inScan.nextInt();
        }

        for (int i = 0; i < rng; i++) {
            brk[arr[i]]++;
        }
        for (int i = 1; i < brkpnt+1; i++) {
            System.out.println(brk[i]);
        }
    }
}
