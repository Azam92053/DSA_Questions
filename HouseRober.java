import java.util.Scanner;

public class HouseRober {

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }  
            System.out.println(rob(arr));
            sc.close();
        }
        public static int rob(int[] nums) {
            // return  robHelper(nums, 0);
            return robDP(nums);
        }
        // recursive approach without dp
        public static int robHelper(int[] nums, int index) {
            if(index >= nums.length){
                return 0;
            }
            if(index >= nums.length - 1){
                return nums[index];
            }
            int pick = nums[index] + robHelper(nums, index + 2);
            int notPick = robHelper(nums, index + 1);

            return Math.max(pick, notPick);
        }
        // dp approach
        public static int robDP(int[] nums) {
            int n = nums.length;
            int[] dp = new int[n];
            dp[0] = nums[0];
            dp[1] = Math.max(nums[0], nums[1]);
            for (int i = 2; i < n; i++) {
                dp[i] = Math.max(nums[i] + dp[i - 2], dp[i - 1]);
            }
            return dp[n - 1];
        }
}