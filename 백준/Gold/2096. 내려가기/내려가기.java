import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int N = Integer.parseInt(br.readLine());
        
        int[][] nums = new int[N][3];
        StringTokenizer st;
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < 3; j++) {
                nums[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        
        int[][][] dp = new int[N][3][2];
        for (int i = 0; i < 3; i++) {
            dp[0][i][0] = nums[0][i];
            dp[0][i][1] = nums[0][i];
        }
        for (int i = 1; i < N; i++) {
            dp[i][0][0] = nums[i][0] + Math.max(dp[i-1][0][0], dp[i-1][1][0]);
            dp[i][0][1] = nums[i][0] + Math.min(dp[i-1][0][1], dp[i-1][1][1]);
            
            dp[i][1][0] = nums[i][1] + Math.max(dp[i-1][0][0], Math.max(dp[i-1][1][0], dp[i-1][2][0]));
            dp[i][1][1] = nums[i][1] + Math.min(dp[i-1][0][1], Math.min(dp[i-1][1][1], dp[i-1][2][1]));
            
            dp[i][2][0] = nums[i][2] + Math.max(dp[i-1][1][0], dp[i-1][2][0]);
            dp[i][2][1] = nums[i][2] + Math.min(dp[i-1][1][1], dp[i-1][2][1]);
        }
        
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < 3; i++) {
            max = Math.max(max, dp[N-1][i][0]);
            min = Math.min(min, dp[N-1][i][1]);
        }
        
        System.out.println(max + " " + min);
    }
}