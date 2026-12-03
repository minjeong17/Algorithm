import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int N = Integer.parseInt(br.readLine());
        int[] nums = new int[N];
        
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            nums[i] = Integer.parseInt(st.nextToken());
        }
        
        Arrays.sort(nums);
        
        int[] picks = new int[3];
        long sum = Long.MAX_VALUE;
        for (int i = 0; i < N; i++) {
            int left = 0;
            int right = N - 1;
            while (left < right) {
                if (left == i) left++;
                else if (right == i) right--;
                else {
                    long tmp = (long) nums[i] + nums[left] + nums[right];
                    
                    if (Math.abs(tmp) < Math.abs(sum)) {
                        picks[0] = i;
                        picks[1] = left;
                        picks[2] = right;

                        sum = tmp;
                    }
                    
                    if (tmp > 0) right--;
                    else left++;
                }
            }
        }
        Arrays.sort(picks);

        System.out.println(nums[picks[0]] + " " + nums[picks[1]] + " " + nums[picks[2]]);
    } 
}