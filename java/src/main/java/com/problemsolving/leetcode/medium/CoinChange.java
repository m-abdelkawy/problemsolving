package com.problemsolving.leetcode.medium;

import java.lang.reflect.Array;
import java.util.Arrays;

/**
 * 322. Coin Change
 * Link: https://leetcode.com/problems/coin-change/
 *
 * @author Mohammed Abdelkawy
 * @version 1.0.0
 * @since 07 Jun 2022
 */
public class CoinChange {
    public int coinChange(int[] coins, int amount) {
        Arrays.sort(coins);
        // 01. Greedy Approach iterative (fails)
        // return coinChangeIterative(coins, amount);

        // 02. dynamic programming approach
        return dpChange(coins, amount);
    }

    /**
     * Greedy approach fails!
     * @param coins array of coins available
     * @param amount the sum of money
     * @return minimum number of coins in the amount if possible, otherwise -1
     */
    private int coinChangeIterative(int[] coins, int amount) {
        int count = 0;
        int maxIndex = coins.length - 1;
        while (amount > 0 && maxIndex >= 0) {
            count += amount / coins[maxIndex];
            amount = amount % coins[maxIndex];
            if (amount == 0)
                break;
            if (maxIndex == 0)
                return -1;
            while (amount > 0 && amount < coins[--maxIndex]) {
                if (maxIndex == 0)
                    return -1;
            }
        }
        return count;
    }

    private int dpChange(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        dp[0] = 0;
        // fill the dp array bottom up (tabulation)
        for(int i = 1; i < amount + 1; i++){
            dp[i] = Integer.MAX_VALUE;
            for(int j = 0; j < coins.length; j++){
                if(i >= coins[j]){
                    if(dp[i - coins[j]] == Integer.MAX_VALUE)
                        continue;
                    dp[i] = Math.min(dp[i], dp[i - coins[j]] + 1);
                }
            }
        }

        return dp[amount] == Integer.MAX_VALUE ? -1 : dp[amount];
    }

    private int coinChangeDp(int[] coins, int amount) {
        int sentinel = amount + 1;
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, sentinel);
        dp[0] = 0;

        // Tabulation: Iterate coin by coin to avoid bounds checks in the inner loop
        for(int coin: coins){
            for(int i = coin; i <= amount; i++){
                dp[i] = Math.min(dp[i], dp[i - coin] + 1);
            }
        }
        return dp[amount] == sentinel ? -1 : dp[amount];
    }

    public static void main(String[] args) {
//        int[] coins = {186, 419, 83, 408};
//        int amount = 6249;

        int[] coins = {1, 2, 5};
        int amount = 11;

        CoinChange c = new CoinChange();

        System.out.println(c.coinChange(coins, amount));
    }
}
