import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        int[] x = new int[n];
        int[] y = new int[n];
        int total = 0;
        for (int i = 0; i < n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            x[i] = Integer.parseInt(st.nextToken());
            y[i] = Integer.parseInt(st.nextToken());

            if (i > 0) {
                total += Math.abs(x[i] - x[i-1]) + Math.abs(y[i] - y[i-1]);
            }
        }

        int answer = total;
        for (int i = 1; i < n - 1; i++) {
            int tmp = total;

            tmp -= Math.abs(x[i] - x[i-1]) + Math.abs(y[i] - y[i-1]);
            tmp -= Math.abs(x[i] - x[i+1]) + Math.abs(y[i] - y[i+1]);

            tmp += Math.abs(x[i-1] - x[i+1]) + Math.abs(y[i-1] - y[i+1]);

            answer = Math.min(answer, tmp);
        }

        System.out.println(answer);
    }
}
