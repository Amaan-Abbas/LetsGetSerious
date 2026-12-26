package graph;

import java.util.Scanner;

public class LIS {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] nums = new int[n];

        for (int i = 0; i < n; i++)
            nums[i] = sc.nextInt();

        Integer[][] dp = new Integer[n][n + 1];

        System.out.println(helper(0, -1, nums, dp));
    }

//    public static int helper(int idx, int prevIdx, int[] nums) {
//
//        if (idx == nums.length)
//            return 0;
//
//        int notTake = helper(idx + 1, prevIdx, nums);
//
//        int take = 0;
//        if (prevIdx == -1 || nums[idx] > nums[prevIdx])
//            take = 1 + helper(idx + 1, idx, nums);
//
//        return Math.max(notTake, take);
//    }

    public static int helper(int idx, int prevIdx, int[] nums, Integer[][] dp) {

        if (idx == nums.length)
            return 0;

        if (dp[idx][prevIdx + 1] != null)
            return dp[idx][prevIdx + 1];

        int notTake = helper(idx + 1, prevIdx, nums, dp);

        int take = 0;
        if (prevIdx == -1 || nums[idx] > nums[prevIdx])
            take = 1 + helper(idx + 1, idx, nums, dp);

        return dp[idx][prevIdx + 1] = Math.max(notTake, take);
    }
}
