import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[][] grid = new int[n][m];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                grid[i][j] = sc.nextInt();

        int answer = -1;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                for (int lenR = 1; lenR <= n - i; lenR++) {
                    for (int lenC = 1; lenC <= m - j; lenC++) {
                        if (lenR * lenC <= answer) continue;

                        boolean flag = true;
                        outer:
                        for (int r = i; r < i + lenR; r++) {
                            for (int c = j; c < j + lenC; c++) {
                                if (grid[r][c] <= 0) {
                                    flag = false;
                                    break outer;
                                }
                            }
                        }

                        if (flag) answer = Math.max(answer, lenR * lenC);
                    }
                }
            }
        }

        System.out.println(answer);
    }
}