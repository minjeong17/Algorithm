import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] grid = new int[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                grid[i][j] = sc.nextInt();

        int[] dr = {-1, -1, 1, 1};
        int[] dc = {1, -1, -1, 1};

        int answer = 0;
        for (int i = 1; i < n; i++) {
            for (int j = 1; j < n; j++) {
                for (int a = 1; a < n; a++) {
                    for (int b = 1; b < n; b++) {
                        int sum = 0;
                        boolean flag = true;
                        int r = i;
                        int c = j;

                        outer:
                        for (int d = 0; d < 4; d++) {
                            int len = d % 2 == 0 ? a : b;
                            for (int t = 0; t < len; t++) {
                                int nr = r + dr[d];
                                int nc = c + dc[d];

                                if (nr < 0 || nr >= n || nc < 0 || nc >= n) {
                                    flag = false;
                                    break outer;
                                }

                                sum += grid[nr][nc];

                                r = nr;
                                c = nc;
                            }
                        }

                        if (flag) answer = Math.max(answer, sum);
                    }
                }
            }
        }

        System.out.println(answer);
    }
}