package graph;

import java.util.Scanner;

public class CoinChange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int amount = sc.nextInt();
        int[] coins = new int[n];

        for (int i = 0; i < n; i++)
            coins[i] = sc.nextInt();

//        Integer[][] dp = new Integer[n][amount + 1];

//        int res = helper(0, amount, coins, dp);
        int res = helper(0, amount, coins);
        System.out.println(res);
    }

    private static int helper(int idx, int amount, int[] coins) {

        if (idx == coins.length - 1) {
            if (amount % coins[idx] == 0)
                return amount / coins[idx];
            else
                return (int) 1e9;
        }

        if (amount == 0)
            return 0;

//        if (dp[idx][amount] != null)
//            return dp[idx][amount];

        int notTake = helper(idx + 1, amount, coins);

        int take = (int) 1e9;
        if (amount >= coins[idx])
            take = 1 + helper(idx, amount - coins[idx], coins);

//        return dp[idx][amount] = Math.min(notTake, take);

        return Math.min(notTake, take);
    }
}
