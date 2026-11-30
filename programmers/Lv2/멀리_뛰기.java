package programmers.Lv2;

public class 멀리_뛰기 {
    public long solution(int n) {
        if (n <= 2) {
            return n;
        }

        final int MOD = 1234567;
        int prev2 = 1;
        int prev1 = 2;

        for (int i = 3; i <= n; i++) {
            int curr = prev1 + prev2;
            if (curr >= MOD) {
                curr -= MOD;
            }
            prev2 = prev1;
            prev1 = curr;
        }

        return prev1;
    }
}
