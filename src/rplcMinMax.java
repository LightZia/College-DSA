import java.util.Scanner;
public class rplcMinMax {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rng = sc.nextInt();
        int[] arr = new int[rng];
        int max = 0;
        int min = 0;

        for (int i = 0; i < rng; i++) {
            arr[i] = sc.nextInt();
            if (arr[max] < arr[i]) {
                max = i;
            }
            else if (arr[min] > arr[i]) {
                min = i;
            }
        }
//        System.out.println(max +  " " + min);
        int temp = arr[max];
        arr[max] = arr[min];
        arr[min] = temp;

        for (int i = 0; i < rng; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}