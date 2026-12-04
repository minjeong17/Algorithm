import java.util.*;
import java.io.*;

public class Main {
    static List<Integer>[] adj;
    static int[] times, dp;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int T = Integer.parseInt(br.readLine());
        for (int t = 0; t < T; t++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int K = Integer.parseInt(st.nextToken());
            
            times = new int[N+1];
            st = new StringTokenizer(br.readLine());
            for (int i = 1; i <= N; i++) {
                times[i] = Integer.parseInt(st.nextToken());
            }
            
            adj = new ArrayList[N+1];
            for (int i = 1; i <= N; i++) {
                adj[i] = new ArrayList<>();
            }
            
            for (int i = 0; i < K; i++) {
                st = new StringTokenizer(br.readLine());
                int X = Integer.parseInt(st.nextToken());
                int Y = Integer.parseInt(st.nextToken());
                
                adj[Y].add(X);
            }
            
            int W = Integer.parseInt(br.readLine());
            
            dp = new int[N+1];
            Arrays.fill(dp, -1);
            
            System.out.println(dfs(W));
        }
    }
    
    public static int dfs(int curr) {
        if (dp[curr] != -1) {
            return dp[curr];
        }
        
        int maxTime = 0;
        for (int prev : adj[curr]) {
            maxTime = Math.max(maxTime, dfs(prev));
        }
        
        dp[curr] = maxTime + times[curr];
        
        return dp[curr];
    }
}