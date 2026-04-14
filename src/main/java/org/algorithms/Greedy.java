package org.algorithms;

import java.util.*;

/**
 * 贪心算法经典问题
 */
public class Greedy {

    /**
     * 1. 分发饼干
     * 每个孩子最多给一块饼干，求能满足多少孩子
     */
    public static int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);

        int i = 0, j = 0;
        while (i < g.length && j < s.length) {
            if (s[j] >= g[i]) {
                i++;  // 孩子满足
            }
            j++;
        }
        return i;
    }

    /**
     * 2. 跳跃游戏
     * 判断能否到达最后一个位置
     */
    public static boolean canJump(int[] nums) {
        int maxReach = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i > maxReach) return false;
            maxReach = Math.max(maxReach, i + nums[i]);
        }
        return true;
    }

    /**
     * 3. 跳跃游戏II
     * 求到达最后一个位置的最小跳跃次数
     */
    public static int jump(int[] nums) {
        if (nums.length <= 1) return 0;

        int jumps = 0, curEnd = 0, curFarthest = 0;
        for (int i = 0; i < nums.length - 1; i++) {
            curFarthest = Math.max(curFarthest, i + nums[i]);
            if (i == curEnd) {
                jumps++;
                curEnd = curFarthest;
            }
        }
        return jumps;
    }

    /**
     * 4. 加油站
     * 找出能绕一圈的起始加油站
     */
    public static int canCompleteCircuit(int[] gas, int[] cost) {
        int total = 0, tank = 0, start = 0;

        for (int i = 0; i < gas.length; i++) {
            int diff = gas[i] - cost[i];
            total += diff;
            tank += diff;

            if (tank < 0) {
                start = i + 1;
                tank = 0;
            }
        }
        return total < 0 ? -1 : start;
    }

    /**
     * 5. 分发糖果
     * 每个孩子至少一个，评分高的比相邻的多
     */
    public static int candy(int[] ratings) {
        int n = ratings.length;
        int[] candies = new int[n];
        Arrays.fill(candies, 1);

        // 从左到右
        for (int i = 1; i < n; i++) {
            if (ratings[i] > ratings[i - 1]) {
                candies[i] = candies[i - 1] + 1;
            }
        }

        // 从右到左
        for (int i = n - 2; i >= 0; i--) {
            if (ratings[i] > ratings[i + 1]) {
                candies[i] = Math.max(candies[i], candies[i + 1] + 1);
            }
        }

        return Arrays.stream(candies).sum();
    }

    /**
     * 6. 任务调度器
     * CPU完成所有任务需要的最短时间
     */
    public static int leastInterval(char[] tasks, int n) {
        int[] count = new int[26];
        for (char task : tasks) {
            count[task - 'A']++;
        }

        int maxCount = 0, maxCountTasks = 0;
        for (int c : count) {
            if (c > maxCount) {
                maxCount = c;
                maxCountTasks = 1;
            } else if (c == maxCount) {
                maxCountTasks++;
            }
        }

        return Math.max(tasks.length, (maxCount - 1) * (n + 1) + maxCountTasks);
    }

    /**
     * 7. 划分字母区间
     * 将字符串划分为尽可能多的片段
     */
    public static List<Integer> partitionLabels(String s) {
        int[] last = new int[26];
        for (int i = 0; i < s.length(); i++) {
            last[s.charAt(i) - 'a'] = i;
        }

        List<Integer> result = new ArrayList<>();
        int start = 0, end = 0;

        for (int i = 0; i < s.length(); i++) {
            end = Math.max(end, last[s.charAt(i) - 'a']);
            if (i == end) {
                result.add(end - start + 1);
                start = i + 1;
            }
        }
        return result;
    }

    /**
     * 8. 无重叠区间
     * 移除最少的区间使剩余区间不重叠
     */
    public static int eraseOverlapIntervals(int[][] intervals) {
        if (intervals.length == 0) return 0;

        Arrays.sort(intervals, (a, b) -> a[1] - b[1]);

        int count = 1;
        int end = intervals[0][1];

        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] >= end) {
                count++;
                end = intervals[i][1];
            }
        }
        return intervals.length - count;
    }

    /**
     * 9. 用最少数量的箭引爆气球
     */
    public static int findMinArrowShots(int[][] points) {
        if (points.length == 0) return 0;

        Arrays.sort(points, (a, b) -> Integer.compare(a[1], b[1]));

        int arrows = 1;
        int end = points[0][1];

        for (int i = 1; i < points.length; i++) {
            if (points[i][0] > end) {
                arrows++;
                end = points[i][1];
            }
        }
        return arrows;
    }

    /**
     * 10. 根据身高重建队列
     */
    public static int[][] reconstructQueue(int[][] people) {
        Arrays.sort(people, (a, b) -> a[0] == b[0] ? a[1] - b[1] : b[0] - a[0]);

        List<int[]> result = new ArrayList<>();
        for (int[] p : people) {
            result.add(p[1], p);
        }
        return result.toArray(new int[people.length][]);
    }

    public static void main(String[] args) {
        // 分发饼干
        System.out.println("=== 分发饼干 ===");
        int[] g = {1, 2, 3};
        int[] s = {1, 1};
        System.out.println("孩子胃口: " + Arrays.toString(g));
        System.out.println("饼干大小: " + Arrays.toString(s));
        System.out.println("满足孩子数: " + findContentChildren(g, s));

        // 跳跃游戏
        System.out.println("\n=== 跳跃游戏 ===");
        int[] nums1 = {2, 3, 1, 1, 4};
        System.out.println("数组: " + Arrays.toString(nums1));
        System.out.println("能否到达终点: " + canJump(nums1));
        System.out.println("最小跳跃次数: " + jump(nums1));

        // 加油站
        System.out.println("\n=== 加油站 ===");
        int[] gas = {1, 2, 3, 4, 5};
        int[] cost = {3, 4, 5, 1, 2};
        System.out.println("起始位置: " + canCompleteCircuit(gas, cost));

        // 分发糖果
        System.out.println("\n=== 分发糖果 ===");
        int[] ratings = {1, 0, 2};
        System.out.println("评分: " + Arrays.toString(ratings));
        System.out.println("最少糖果: " + candy(ratings));

        // 划分字母区间
        System.out.println("\n=== 划分字母区间 ===");
        String str = "ababcbacadefegdehijhklij";
        System.out.println("字符串: " + str);
        System.out.println("分区长度: " + partitionLabels(str));
    }
}