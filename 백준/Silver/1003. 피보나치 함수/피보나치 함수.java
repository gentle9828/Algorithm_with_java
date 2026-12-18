import java.io.*;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        // N의 최댓값이 40이므로 0과 1의 호출 횟수를 미리 계산
        int[][] dp = new int[41][2];
        dp[0][0] = 1; // N=0일 때 0 호출 횟수
        dp[0][1] = 0; // N=0일 때 1 호출 횟수
        dp[1][0] = 0; // N=1일 때 0 호출 횟수
        dp[1][1] = 1; // N=1일 때 1 호출 횟수

        for (int i = 2; i <= 40; i++) {
            dp[i][0] = dp[i - 1][0] + dp[i - 2][0];
            dp[i][1] = dp[i - 1][1] + dp[i - 2][1];
        }

        StringTokenizer st = new StringTokenizer(br.readLine());
        int T = Integer.parseInt(st.nextToken());

        for (int i = 0; i < T; i++) {
            st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());

            bw.write(dp[n][0] + " " + dp[n][1]);
            bw.newLine();
        }

        bw.flush();
        bw.close();
        br.close();
    }
}