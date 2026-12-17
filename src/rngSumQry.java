import java.util.Scanner;
public class rngSumQry {
    public static void main(String[] args) {
        Scanner inScan = new Scanner(System.in);
        int rng = inScan.nextInt();
        int itr =  inScan.nextInt();
        long[] prefix = new long[rng + 1];

        for (int i = 1; i <= rng; i++) {
            int x = inScan.nextInt();
            prefix[i] = prefix[i - 1] + x;
        }

        for (int i = 0; i < itr; i++) {
            int a = inScan.nextInt();
            int b = inScan.nextInt();

            long sum = prefix[b] - prefix[a-1];
            System.out.println(sum);
        }
    }
}
