import java.util.*;

public class Main {
    public static int n, m;
    public static int[][] grid;
    public static boolean[][] visited;
    public static int[] dr = {-1, 1, 0, 0};
    public static int[] dc = {0, 0, -1, 1};
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        m = sc.nextInt();
        grid = new int[n][m];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                grid[i][j] = sc.nextInt();

        
        int time = 0;
        int answer = 0;
        while (true) {
            visited = new boolean[n][m];
            List<int[]> out = bfs(0, 0);

            int cnt = 0;
            for (int i = 0; i < out.size(); i++) {
                int[] currOut = out.get(i);

                for (int d = 0; d < 4; d++) {
                    int nr = currOut[0] + dr[d];
                    int nc = currOut[1] + dc[d];

                    if (nr < 0 || nr >= n || nc < 0 || nc >= m) continue;
                    if (grid[nr][nc] == 0 || visited[nr][nc]) continue;

                    visited[nr][nc] = true;
                    grid[nr][nc] = 0;
                    cnt++;
                }
            }

            if (cnt == 0) break;

            time++;
            answer = cnt;
        }

        System.out.println(time + " " + answer);
    }

    public static List<int[]> bfs(int r, int c) {
        Queue<int[]> q = new LinkedList<>();

        q.add(new int[] {r, c});
        visited[r][c] = true;

        List<int[]> out = new ArrayList<>();
        out.add(new int[] {r, c});

        while (!q.isEmpty()) {
            int[] curr = q.poll();

            for (int d = 0; d < 4; d++) {
                int nr = curr[0] + dr[d];
                int nc = curr[1] + dc[d];

                if (nr < 0 || nr >= n || nc < 0 || nc >= m) continue;
                if (grid[nr][nc] == 1 || visited[nr][nc]) continue;

                visited[nr][nc] = true;
                q.add(new int[] {nr, nc});
                out.add(new int[] {nr, nc});
            }
        }

        return out;
    }
}