import java.util.Scanner;
public class nghbr8 {
    public static void main(String[] args) {
        Scanner inScan = new Scanner(System.in);

        int r = inScan.nextInt();
        int c = inScan.nextInt();
        char[][] arr = new char[r][c];

        for (int i = 0; i < r; i++) {
            String s = inScan.next();
            for (int j = 0; j < c; j++) {
                arr[i][j] = s.charAt(j);
            }
        }

        int x = inScan.nextInt()-1;
        int y = inScan.nextInt()-1;
        boolean flag = true;
        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                if (dx == 0 && dy == 0) {
                    continue;
                }
                int nx = x + dx;
                int ny = y + dy;
                if (nx >= 0 && ny >= 0 && nx < r && ny < c) {
                    if (arr[nx][ny] != 'x') {
                        flag = false;
                        break;
                    }
                }
            }
        }
        if (flag) {
            System.out.println("yes");
        }
        else {
            System.out.println("no");
        }
    }
}
