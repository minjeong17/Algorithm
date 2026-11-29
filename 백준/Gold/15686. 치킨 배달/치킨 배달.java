import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.StringTokenizer;

public class Main {
	static int N, M;
	static int[][] city;
	static List<Integer[]> house, chicken;
	static int[] sel;
	static int ans; // 도시의 총 치킨거리
	static int minDis; // 최종 답
	
	public static void main(String[] args) throws IOException {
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
			sel[sidx] = i;  // sel에는 인덱스 정보 저장
			comb(i+1, sidx+1, num);
		}
	}
}
