package org.algorithms;

import java.util.*;

/**
 * 动态规划经典问题集合
 */
public class DynamicProgramming {

    /**
     * 1. 斐波那契数列
     * dp[i] = dp[i-1] + dp[i-2]
     */
    public static long fibonacci(int n) {
        if (n <= 1) return n;
        long prev = 0, curr = 1;
        for (int i = 2; i <= n; i++) {
            long next = prev + curr;
            prev = curr;
            curr = next;
        }
        return curr;
    }

    /**
     * 2. 爬楼梯（每次可爬1或2阶）
     * 等价于斐波那契
     */
    public static long climbStairs(int n) {
        return fibonacci(n + 1);
    }

    /**
     * 3. 最大子数组和（Kadane算法）
     */
    public static int maxSubArray(int[] nums) {
        int maxSum = nums[0];
        int currentSum = nums[0];
        for (int i = 1; i < nums.length; i++) {
            currentSum = Math.max(nums[i], currentSum + nums[i]);
            maxSum = Math.max(maxSum, currentSum);
        }
        return maxSum;
    }

    /**
     * 4. 最长递增子序列 (LIS)
     * O(n log n) 解法
     */
    public static int lengthOfLIS(int[] nums) {
        List<Integer> tails = new ArrayList<>();
        for (int num : nums) {
            int left = 0, right = tails.size();
            while (left < right) {
                int mid = left + (right - left) / 2;
                if (tails.get(mid) < num) {
                    left = mid + 1;
                } else {
                    right = mid;
                }
            }
            if (left == tails.size()) {
                tails.add(num);
            } else {
                tails.set(left, num);
            }
        }
        return tails.size();
    }

    /**
     * 5. 0-1背包问题
     * dp[j] = max(dp[j], dp[j-weight[i]] + value[i])
     */
    public static int knapsack(int[] weights, int[] values, int capacity) {
        int n = weights.length;
        int[] dp = new int[capacity + 1];
        for (int i = 0; i < n; i++) {
            for (int j = capacity; j >= weights[i]; j--) {
                dp[j] = Math.max(dp[j], dp[j - weights[i]] + values[i]);
            }
        }
        return dp[capacity];
    }

    /**
     * 6. 完全背包问题（物品可重复使用）
     */
    public static int unboundedKnapsack(int[] weights, int[] values, int capacity) {
        int[] dp = new int[capacity + 1];
        for (int i = 0; i < weights.length; i++) {
            for (int j = weights[i]; j <= capacity; j++) {
                dp[j] = Math.max(dp[j], dp[j - weights[i]] + values[i]);
            }
        }
        return dp[capacity];
    }

    /**
     * 7. 零钱兑换（最少硬币数）
     */
    public static int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1);
        dp[0] = 0;
        for (int i = 1; i <= amount; i++) {
            for (int coin : coins) {
                if (coin <= i) {
                    dp[i] = Math.min(dp[i], dp[i - coin] + 1);
                }
            }
        }
        return dp[amount] > amount ? -1 : dp[amount];
    }

    /**
     * 8. 编辑距离
     * 将word1转换为word2的最少操作数
     */
    public static int minDistance(String word1, String word2) {
        int m = word1.length(), n = word2.length();
        int[][] dp = new int[m + 1][n + 1];

        for (int i = 0; i <= m; i++) dp[i][0] = i;
        for (int j = 0; j <= n; j++) dp[0][j] = j;

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];
                } else {
                    dp[i][j] = 1 + Math.min(dp[i - 1][j - 1],  // 替换
                                   Math.min(dp[i - 1][j],      // 删除
                                           dp[i][j - 1]));     // 插入
                }
            }
        }
        return dp[m][n];
    }

    /**
     * 9. 最长公共子序列 (LCS)
     */
    public static int longestCommonSubsequence(String text1, String text2) {
        int m = text1.length(), n = text2.length();
        int[][] dp = new int[m + 1][n + 1];

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }
        return dp[m][n];
    }

    /**
     * 10. 最长回文子串
     */
    public static String longestPalindrome(String s) {
        int n = s.length();
        boolean[][] dp = new boolean[n][n];
        int maxLen = 1, start = 0;

        // 单字符都是回文
        for (int i = 0; i < n; i++) {
            dp[i][i] = true;
        }

        for (int len = 2; len <= n; len++) {
            for (int i = 0; i <= n - len; i++) {
                int j = i + len - 1;
                if (s.charAt(i) == s.charAt(j)) {
                    if (len == 2 || dp[i + 1][j - 1]) {
                        dp[i][j] = true;
                        if (len > maxLen) {
                            maxLen = len;
                            start = i;
                        }
                    }
                }
            }
        }
        return s.substring(start, start + maxLen);
    }

    /**
     * 11. 最小路径和（网格）
     */
    public static int minPathSum(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int[][] dp = new int[m][n];

        dp[0][0] = grid[0][0];
        for (int i = 1; i < m; i++) dp[i][0] = dp[i - 1][0] + grid[i][0];
        for (int j = 1; j < n; j++) dp[0][j] = dp[0][j - 1] + grid[0][j];

        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                dp[i][j] = Math.min(dp[i - 1][j], dp[i][j - 1]) + grid[i][j];
            }
        }
        return dp[m - 1][n - 1];
    }

    /**
     * 12. 打家劫舍
     * 不能偷相邻的房子
     */
    public static int rob(int[] nums) {
        if (nums.length == 0) return 0;
        if (nums.length == 1) return nums[0];

        int prev2 = 0, prev1 = nums[0];
        for (int i = 1; i < nums.length; i++) {
            int curr = Math.max(prev1, prev2 + nums[i]);
            prev2 = prev1;
            prev1 = curr;
        }
        return prev1;
    }

    public static void main(String[] args) {
        System.out.println("=== 动态规划经典问题 ===\n");

        // 斐波那契
        System.out.println("斐波那契(10) = " + fibonacci(10));
        System.out.println("爬楼梯(10) = " + climbStairs(10));

        // 最大子数组
        int[] nums = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println("\n最大子数组和: " + maxSubArray(nums));

        // LIS
        int[] lisNums = {10, 9, 2, 5, 3, 7, 101, 18};
        System.out.println("最长递增子序列长度: " + lengthOfLIS(lisNums));

        // 背包问题
        int[] weights = {2, 3, 4, 5};
        int[] values = {3, 4, 5, 6};
        System.out.println("\n0-1背包(容量5): " + knapsack(weights, values, 5));
        System.out.println("完全背包(容量5): " + unboundedKnapsack(weights, values, 5));

        // 零钱兑换
        int[] coins = {1, 2, 5};
        System.out.println("\n零钱兑换(金额11): " + coinChange(coins, 11) + " 个硬币");

        // 编辑距离
        System.out.println("\n编辑距离(horse, ros) = " + minDistance("horse", "ros"));

        // LCS
        System.out.println("LCS(abcde, ace) = " + longestCommonSubsequence("abcde", "ace"));

        // 最长回文子串
        System.out.println("\n最长回文子串: " + longestPalindrome("babad"));

        // 最小路径和
        int[][] grid = {{1, 3, 1}, {1, 5, 1}, {4, 2, 1}};
        System.out.println("最小路径和: " + minPathSum(grid));

        // 打家劫舍
        int[] houses = {2, 7, 9, 3, 1};
        System.out.println("\n打家劫舍最大金额: " + rob(houses));
    }
}