import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int r = sc.nextInt();
        int c = sc.nextInt();

        boolean[][] map = new boolean[n][n];
        map[r-1][c-1] = true;

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        int dist = 1;
        List<int[]> bombs = new ArrayList<>();
        bombs.add(new int[] {r-1, c-1});

        Queue<int[]> coord = new LinkedList<>();
        for (int t = 0; t < m; t++) {
            for (int i = 0; i < bombs.size(); i++) {
                int[] curr = bombs.get(i);

                for (int d = 0; d < 4; d++) {
                    int nr = curr[0] + dr[d] * dist;
                    int nc = curr[1] + dc[d] * dist;

                    if (nr < 0 || nr >= n || nc < 0 || nc >= n) continue;
                    if (map[nr][nc]) continue;

                    coord.add(new int[] {nr, nc});
                }
            }

            while (!coord.isEmpty()) {
                int[] curr = coord.poll();

                bombs.add(curr);
                map[curr[0]][curr[1]] = true;
            }

            dist *= 2;
        }

        System.out.println(bombs.size());
    }
}