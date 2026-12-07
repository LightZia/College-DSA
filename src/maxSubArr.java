import java.util.Scanner;
public class maxSubArr {
    public static void main(String[] args) {
        Scanner inScan = new Scanner(System.in);

        int cycle = inScan.nextInt();

        for (int a = 0; a < cycle; a++) {
            int rng = inScan.nextInt();
            int[] arr = new int[rng];

            for (int i = 0; i < rng; i++) {
                arr[i] = inScan.nextInt();
            }

            for (int i = 0; i < rng; i++) {
                int max = i;
                for (int j = i; j < rng; j++) {
                    if (arr[j] > arr[max]) {
                        max = j;
                        System.out.print(arr[max] + " ");
                    }
                    else {
                        System.out.print(arr[max] + " ");
                    }
                }
            }
            System.out.println();
        }
    }
}