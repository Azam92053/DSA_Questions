import java.util.Scanner;

public class climbingStares {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int dp[] = new int[n + 1];
        System.out.println(climbStairs(n, dp));
        sc.close();
    }


    public static int climbStairs(int n, int[] dp) {
        if (n == 1) {
            return 1;
        }
        if (n == 2) {
            return 2;
        }
        if (n < 0) {
            return 0;
        }
        if(dp[n] != 0){
            return dp[n];
        }
        dp[n] = climbStairs(n - 1, dp) + climbStairs(n - 2, dp);
        return dp[n];
    }

}
