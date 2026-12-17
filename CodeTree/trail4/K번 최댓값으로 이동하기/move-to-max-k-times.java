import java.util.*;
import java.io.*;

public class Main {
    public static int N;
    public static int[][] grid;
    public static int[] dr = {-1, 1, 0, 0};
    public static int[] dc = {0, 0, -1, 1};
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

        grid = new int[N][N];
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < N; j++) {
                grid[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        st = new StringTokenizer(br.readLine());
        int locR = Integer.parseInt(st.nextToken()) - 1;
        int locC = Integer.parseInt(st.nextToken()) - 1;

        for (int i = 0; i < K; i++) {
            int[] res = bfs(locR, locC, grid[locR][locC]);
            if (res == null) {
                break;
            } else {
                locR = res[1];
                locC = res[2];
            }
        }

        System.out.println((locR + 1) + " " + (locC + 1));
    } 

    public static int[] bfs(int r, int c, int n) {
        Queue<int[]> q = new LinkedList<>();
        boolean[][] visited = new boolean[N][N];

        q.add(new int[] {r, c});
        visited[r][c] = true;

        PriorityQueue<int[]> pq = new PriorityQueue<>((o1, o2) -> {  // 0 : grid[r][c] / 1 : r / 2 : c
            if (o1[0] == o2[0]) {
                if (o1[1] == o2[1]) return o1[2] - o2[2];
                return o1[1] - o2[1];
            }
            return o2[0] - o1[0];
        });

        while (!q.isEmpty()) {
            int[] curr = q.poll();

            for (int d = 0; d < 4; d++) {
                int nr = curr[0] + dr[d];
                int nc = curr[1] + dc[d];

                if (nr < 0 || nr >= N || nc < 0 || nc >= N) continue;
                if (grid[nr][nc] >= n || visited[nr][nc]) continue;

                visited[nr][nc] = true;
                pq.add(new int[] {grid[nr][nc], nr, nc});
                q.add(new int[] {nr, nc});
            }
        }

        if (pq.isEmpty()) return null;
        else return pq.poll();
    }
}