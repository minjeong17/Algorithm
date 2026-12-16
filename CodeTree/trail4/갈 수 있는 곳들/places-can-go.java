import java.util.*;

public class Main {
    public static int n, k, answer;
    public static int[][] grid;
    public static boolean[][] visited;
    public static int[] dr = {-1, 1, 0, 0};
    public static int[] dc = {0, 0, -1, 1};
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        k = sc.nextInt();
        grid = new int[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                grid[i][j] = sc.nextInt();
        int[][] starts = new int[k][2];
        for (int i = 0; i < k; i++) {
            starts[i][0] = sc.nextInt();
            starts[i][1] = sc.nextInt();
        }

        visited = new boolean[n][n];
        for (int i = 0; i < k; i++) {
            int startR = starts[i][0] - 1;
            int startC = starts[i][1] - 1;

            if (!visited[startR][startC]) bfs(startR, startC);
        }

        System.out.println(answer);
    }

    public static void bfs(int r, int c) {
        Queue<int[]> q = new LinkedList<>();
        
        q.add(new int[] {r, c});
        visited[r][c] = true;
        answer++;

        while (!q.isEmpty()) {
            int[] curr = q.poll();

            for (int d = 0; d < 4; d++) {
                int nr = curr[0] + dr[d];
                int nc = curr[1] + dc[d];

                if (nr < 0 || nr >= n || nc < 0 || nc >= n) continue;
                if (grid[nr][nc] == 1 || visited[nr][nc]) continue;

                visited[nr][nc] = true;
                answer++;
                q.add(new int[] {nr, nc});
            }
        }

    }
}