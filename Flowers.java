package codeForces;
import java.io.*;

public class Flowers {
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		String[] firstLine = br.readLine().trim().split(" ");
		int t = Integer.parseInt(firstLine[0]);
		int k = Integer.parseInt(firstLine[1]);

		int MOD = 1000000007;
		int MAX = 100005;

		long[] dp = new long[MAX];
		long[] pref = new long[MAX];

		dp[0] = 1;
		for (int i = 1; i < MAX; i++) {
			dp[i] = dp[i - 1];
			if (i >= k) {
				dp[i] = (dp[i] + dp[i - k]) % MOD;
			}
		}

		for (int i = 1; i < MAX; i++) {
			pref[i] = (pref[i - 1] + dp[i]) % MOD;
		}

		StringBuilder sb = new StringBuilder();
		while (t-- > 0) {
			String[] line = br.readLine().trim().split(" ");
			int a = Integer.parseInt(line[0]);
			int b = Integer.parseInt(line[1]);
			long ans = (pref[b] - pref[a - 1] + MOD) % MOD;
			sb.append(ans).append("\n");
		}
		System.out.print(sb);
	}
}
