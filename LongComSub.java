import java.util.Scanner;

public class LongComSub {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s1 = sc.nextLine();
        String s2 = sc.nextLine();
        System.out.println(LongestCommonSubsequence(s1, s2));
        sc.close();

    }
    // dp approach bottom up
    public static int LongestCommonSubsequence(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();
        int[][] dp = new int[m + 1][n + 1];
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }
        return dp[m][n];
    }

    // recursive approach without dp
    public static int LongestCommonSubsequenceRec(String s1, String s2, int m, int n) {
        if (m == 0 || n == 0) {
            return 0;
        }
        if (s1.charAt(m - 1) == s2.charAt(n - 1)) {
            return 1 + LongestCommonSubsequenceRec(s1, s2, m - 1, n - 1);
        } else {
            return Math.max(LongestCommonSubsequenceRec(s1, s2, m - 1, n), LongestCommonSubsequenceRec(s1, s2, m, n - 1));
        }
    }
}