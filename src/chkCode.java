import java.util.Scanner;
public class chkCode {
    public static void main(String[] args) {
        Scanner inScan = new Scanner(System.in);
        int A = inScan.nextInt();
        int B = inScan.nextInt();
        String str = inScan.next();

        int count = 0;

//        System.out.println(str);

        int i = 0;
        for (i = 0; i < str.length(); i++) {
            if (str.charAt(i) == '-') {
                if (i == A) {
                    count++;
                }
                else if (i != A) {
                    System.out.println("No");
                    return;
                }
            }
            else {
                continue;
            }
        }
        if (count > 1 || count == 0) {
            System.out.println("No");
        }
        else {
            System.out.println("Yes");
        }
    }
}