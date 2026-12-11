import java.util.*;

public class Main {
    static class Rect {
        int r1, c1, r2, c2;
        int sum;

        public Rect(int r1, int c1, int r2, int c2, int sum) {
            this.r1 = r1;
            this.c1 = c1;
            this.r2 = r2;
            this.c2 = c2;
            this.sum = sum;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[][] grid = new int[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                grid[i][j] = sc.nextInt();
            }
        }

        List<Rect> rects = new ArrayList<>();
        for (int r1 = 0; r1 < n; r1++) {
            for (int c1 = 0; c1 < m; c1++) {
                for (int r2 = r1; r2 < n; r2++) {
                    for (int c2 = c1; c2 < m; c2++) {

                        int sum = 0;
                        for (int r = r1; r <= r2; r++) {
                            for (int c = c1; c <= c2; c++) {
                                sum += grid[r][c];
                            }
                        }

                        rects.add(new Rect(r1, c1, r2, c2, sum));
                    }
                }
            }
        }

        int answer = Integer.MIN_VALUE;
        for (int i = 0; i < rects.size(); i++) {
            Rect rect1 = rects.get(i);
            for (int j = i + 1; j < rects.size(); j++) {
                Rect rect2 = rects.get(j);

                if (rect1.r2 < rect2.r1 || rect2.r2 < rect1.r1 || rect1.c2 < rect2.c1 || rect2.c2 < rect1.c1) {
                    answer = Math.max(answer, rect1.sum + rect2.sum);
                }
            }
        }

        System.out.println(answer);
    }
}