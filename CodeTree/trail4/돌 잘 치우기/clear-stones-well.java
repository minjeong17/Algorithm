import java.util.*;

public class Main {
    public static int n, answer;
    public static int[] sel;
    public static int[][] grid, startPoints;
    public static List<int[]> rocks;
    public static int[] dr = {-1, 1, 0, 0};
    public static int[] dc = {0, 0, -1, 1};
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        int k = sc.nextInt();
        int m = sc.nextInt();
        grid = new int[n][n];
        rocks = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                grid[i][j] = sc.nextInt();
                if (grid[i][j] == 1) rocks.add(new int[] {i, j});
            }
        }
        startPoints = new int[k][2];
        for (int i = 0; i < k; i++) {
            startPoints[i][0] = sc.nextInt() - 1;
            startPoints[i][1] = sc.nextInt() - 1;
        }

        answer = 0;
        sel = new int[m];
        comb(0, 0, m);

        System.out.println(answer);
    }

    public static void comb(int idx, int sidx, int s) {
        if (sidx == s) {
            for (int r : sel) {
                grid[rocks.get(r)[0]][rocks.get(r)[1]] = 0;
            }
            bfs();
            for (int r : sel) {
                grid[rocks.get(r)[0]][rocks.get(r)[1]] = 1;
            }
            return;
        }

        for (int i = idx; i < rocks.size(); i++) {
            sel[sidx] = i;
            comb(i + 1, sidx + 1, s);
        }
    }

    public static void bfs() {
        Queue<int[]> q = new LinkedList<>();
        boolean[][] visited = new boolean[n][n];

        int cnt = 0;
        for (int[] sp : startPoints) {
            q.add(sp);
            visited[sp[0]][sp[1]] = true;
            cnt++;
        }

        while (!q.isEmpty()) {
            int[] curr = q.poll();

            for (int d = 0; d < 4; d++) {
                int nr = curr[0] + dr[d];
                int nc = curr[1] + dc[d];

                if (nr < 0 || nr >= n || nc < 0 || nc >= n) continue;
                if (grid[nr][nc] == 1 || visited[nr][nc]) continue;

                cnt++;
                visited[nr][nc] = true;
                q.add(new int[] {nr, nc});
            }
        }

        answer = Math.max(answer, cnt);
    }
}