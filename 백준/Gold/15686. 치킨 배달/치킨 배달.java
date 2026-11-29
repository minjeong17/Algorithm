import java.util.*;
import java.io.*;

public class Main {
	static int N, M;
	static int[][] city;
	static List<Integer[]> house, chicken;
	static int[] sel;
	static int ans; 
	static int minDis;
	
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		StringTokenizer st = new StringTokenizer(br.readLine());
		N = Integer.parseInt(st.nextToken());
		M = Integer.parseInt(st.nextToken());
		
		city = new int[N+1][N+1];
		
		house = new ArrayList<>();
		chicken = new ArrayList<>();
		for (int i = 1; i <= N; i++) {
			st = new StringTokenizer(br.readLine());
			for (int j = 1; j <= N; j++) {
				int info = Integer.parseInt(st.nextToken());
				city[i][j] = info;
				if (info == 1) {
					house.add(new Integer[]{i, j});
				} else if (info == 2) {
					chicken.add(new Integer[]{i, j});
				}
			}
		}
		
		minDis = Integer.MAX_VALUE;
		for (int i = 1; i <= M; i++) {
			sel = new int[i];
			comb(0, 0, i);
		}
		
		System.out.println(minDis);
	}

	public static void comb(int idx, int sidx, int num) {
		if (sidx == num) {
			ans = 0;
			for (Integer[] aa : house) {
				int minDisChicHouse = Integer.MAX_VALUE;
				for (int n : sel) {
					minDisChicHouse = Math.min(minDisChicHouse, (Math.abs(aa[0]- chicken.get(n)[0]) 
							+ Math.abs(aa[1]- chicken.get(n)[1]))) ;
				}
				ans += minDisChicHouse;
			}
			minDis = Math.min(minDis, ans);
			return;
		}
		
		for (int i = idx; i < chicken.size(); i++) {
			sel[sidx] = i; 
			comb(i+1, sidx+1, num);
		}
	}
}
