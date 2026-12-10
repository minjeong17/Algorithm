import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int L = Integer.parseInt(st.nextToken());
        
        int[] loc = new int[N+2];
        loc[0] = 0;
        loc[N+1] = L;
        if (N > 0) {
            st = new StringTokenizer(br.readLine());
            
            for (int i = 1; i <= N; i++) {
                loc[i] = Integer.parseInt(st.nextToken());
            }
        }
        
        Arrays.sort(loc);
        
        int left = 1;        
        int right = L;
        while (left < right) {
            int mid = (left + right) / 2;
            
            int count = 0;
            for (int i = 1; i < loc.length; i++) {
                count += (loc[i] - loc[i-1] - 1) / mid;
            }
            
            if (count > M) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        
        System.out.println(left);
    }
}