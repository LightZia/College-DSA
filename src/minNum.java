import java.util.Scanner;
public class minNum {
    public static void main(String[] args) {
        Scanner inScan = new Scanner(System.in);

        int rng = inScan.nextInt();
        int count = 0;
        int[] arr = new int[rng];

        for (int i = 0; i < rng; i++) {
            arr[i] = inScan.nextInt();
        }

        int j = 0;
        while (arr[j] / 2 != 0) {
            for (int i = 0; i < rng; i++) {
                if (arr[i] % 2 != 0) {
                    System.out.println(count);
                    return;
                }
                arr[i] = arr[i] / 2;
            }
            count++;
        }
        System.out.println(count);
    }
}
