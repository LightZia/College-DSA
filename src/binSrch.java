import java.util.Arrays;
import java.util.Scanner;
public class binSrch {
    public static void main(String[] args) {
        Scanner inScan = new Scanner(System.in);
        int rng = inScan.nextInt();
        int itr =  inScan.nextInt();
        long[] arr = new long[rng];

        for (int i = 0; i < rng; i++) {
            arr[i] = inScan.nextLong();
        }

        Arrays.sort(arr);

        while (itr-- > 0) {
            int x = inScan.nextInt();
            int low = 0;
            int high = rng - 1;
            while (low <= high) {
                int mid = low + (high - low) / 2;
                if (arr[mid] == x) {
                    System.out.println("found");
                    break;
                }
                else if (arr[mid] < x) {
                    low = mid + 1;
                }
                else if (arr[mid] > x) {
                    high = mid - 1;
                }
            }
            if (low > high) {
                System.out.println("not found");
            }
        }
    }
}
