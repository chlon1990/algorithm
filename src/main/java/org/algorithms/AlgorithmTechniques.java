package org.algorithms;

import java.util.*;

/**
 * 常用算法技巧集合
 * 滑动窗口、前缀和、差分数组、位运算等
 */
public class AlgorithmTechniques {

    /**
     * ==================== 前缀和技巧 ====================
     */

    // 前缀和数组
    static class PrefixSum {
        private long[] prefix;

        public PrefixSum(int[] nums) {
            prefix = new long[nums.length + 1];
            for (int i = 0; i < nums.length; i++) {
                prefix[i + 1] = prefix[i] + nums[i];
            }
        }

        // 查询区间 [left, right] 的和
        public long rangeSum(int left, int right) {
            return prefix[right + 1] - prefix[left];
        }
    }

    /**
     * 二维前缀和
     */
    static class PrefixSum2D {
        private long[][] prefix;
        private int rows, cols;

        public PrefixSum2D(int[][] matrix) {
            rows = matrix.length;
            cols = matrix[0].length;
            prefix = new long[rows + 1][cols + 1];

            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    prefix[i + 1][j + 1] = prefix[i][j + 1] + prefix[i + 1][j]
                                         - prefix[i][j] + matrix[i][j];
                }
            }
        }

        // 查询子矩阵 (r1,c1) 到 (r2,c2) 的和
        public long rangeSum(int r1, int c1, int r2, int c2) {
            return prefix[r2 + 1][c2 + 1] - prefix[r1][c2 + 1]
                 - prefix[r2 + 1][c1] + prefix[r1][c1];
        }
    }

    /**
     * ==================== 差分数组技巧 ====================
     */

    // 差分数组（用于区间修改）
    static class DifferenceArray {
        private int[] diff;

        public DifferenceArray(int[] nums) {
            diff = new int[nums.length];
            diff[0] = nums[0];
            for (int i = 1; i < nums.length; i++) {
                diff[i] = nums[i] - nums[i - 1];
            }
        }

        // 区间 [left, right] 每个元素加 val
        public void rangeAdd(int left, int right, int val) {
            diff[left] += val;
            if (right + 1 < diff.length) {
                diff[right + 1] -= val;
            }
        }

        // 获取修改后的数组
        public int[] getResult() {
            int[] result = new int[diff.length];
            result[0] = diff[0];
            for (int i = 1; i < diff.length; i++) {
                result[i] = result[i - 1] + diff[i];
            }
            return result;
        }
    }

    /**
     * ==================== 位运算技巧 ====================
     */

    // 判断是否为2的幂
    public static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }

    // 统计1的个数
    public static int countOnes(int n) {
        int count = 0;
        while (n != 0) {
            n &= (n - 1);  // 消除最低位的1
            count++;
        }
        return count;
    }

    // 判断第k位是否为1
    public static boolean isBitSet(int n, int k) {
        return (n & (1 << k)) != 0;
    }

    // 设置第k位为1
    public static int setBit(int n, int k) {
        return n | (1 << k);
    }

    // 清除第k位
    public static int clearBit(int n, int k) {
        return n & ~(1 << k);
    }

    // 翻转第k位
    public static int toggleBit(int n, int k) {
        return n ^ (1 << k);
    }

    // 只出现一次的数字（其他出现两次）
    public static int singleNumber(int[] nums) {
        int result = 0;
        for (int num : nums) {
            result ^= num;
        }
        return result;
    }

    /**
     * ==================== 摩尔投票法 ====================
     */

    // 多数元素（出现次数超过 n/2）
    public static int majorityElement(int[] nums) {
        int candidate = nums[0], count = 1;
        for (int i = 1; i < nums.length; i++) {
            if (count == 0) {
                candidate = nums[i];
                count = 1;
            } else if (nums[i] == candidate) {
                count++;
            } else {
                count--;
            }
        }
        return candidate;
    }

    /**
     * ==================== 单调栈 ====================
     */

    // 下一个更大元素
    public static int[] nextGreaterElement(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];
        Arrays.fill(result, -1);
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && nums[stack.peek()] < nums[i]) {
                result[stack.pop()] = nums[i];
            }
            stack.push(i);
        }
        return result;
    }

    // 每日温度
    public static int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] result = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && temperatures[stack.peek()] < temperatures[i]) {
                int prev = stack.pop();
                result[prev] = i - prev;
            }
            stack.push(i);
        }
        return result;
    }

    /**
     * ==================== 单调队列 ====================
     */

    // 滑动窗口最大值
    public static int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] result = new int[n - k + 1];
        Deque<Integer> deque = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            // 移除窗口外的元素
            while (!deque.isEmpty() && deque.peekFirst() < i - k + 1) {
                deque.pollFirst();
            }
            // 维护单调递减
            while (!deque.isEmpty() && nums[deque.peekLast()] < nums[i]) {
                deque.pollLast();
            }
            deque.offerLast(i);

            if (i >= k - 1) {
                result[i - k + 1] = nums[deque.peekFirst()];
            }
        }
        return result;
    }

    public static void main(String[] args) {
        // 前缀和测试
        System.out.println("=== 前缀和 ===");
        int[] arr = {1, 2, 3, 4, 5};
        PrefixSum ps = new PrefixSum(arr);
        System.out.println("数组: " + Arrays.toString(arr));
        System.out.println("区间[1,3]的和: " + ps.rangeSum(1, 3));

        // 二维前缀和
        System.out.println("\n=== 二维前缀和 ===");
        int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        PrefixSum2D ps2d = new PrefixSum2D(matrix);
        System.out.println("子矩阵(0,0)-(1,1)的和: " + ps2d.rangeSum(0, 0, 1, 1));

        // 差分数组
        System.out.println("\n=== 差分数组 ===");
        int[] original = {1, 2, 3, 4, 5};
        DifferenceArray da = new DifferenceArray(original);
        da.rangeAdd(1, 3, 2);  // 区间[1,3]每个元素+2
        System.out.println("区间[1,3]+2后: " + Arrays.toString(da.getResult()));

        // 位运算
        System.out.println("\n=== 位运算技巧 ===");
        System.out.println("8是2的幂: " + isPowerOfTwo(8));
        System.out.println("7是2的幂: " + isPowerOfTwo(7));
        System.out.println("7的二进制中1的个数: " + countOnes(7));
        System.out.println("只出现一次的数: " + singleNumber(new int[]{1, 2, 2, 1, 3}));

        // 摩尔投票
        System.out.println("\n=== 摩尔投票法 ===");
        System.out.println("多数元素: " + majorityElement(new int[]{2, 2, 1, 1, 1, 2, 2}));

        // 单调栈
        System.out.println("\n=== 单调栈 ===");
        int[] nums = {2, 1, 2, 4, 3};
        System.out.println("数组: " + Arrays.toString(nums));
        System.out.println("下一个更大元素: " + Arrays.toString(nextGreaterElement(nums)));

        // 每日温度
        System.out.println("\n=== 每日温度 ===");
        int[] temps = {73, 74, 75, 71, 69, 72, 76, 73};
        System.out.println("温度: " + Arrays.toString(temps));
        System.out.println("几天后更热: " + Arrays.toString(dailyTemperatures(temps)));

        // 滑动窗口最大值
        System.out.println("\n=== 滑动窗口最大值 ===");
        int[] slideArr = {1, 3, -1, -3, 5, 3, 6, 7};
        System.out.println("数组: " + Arrays.toString(slideArr));
        System.out.println("窗口k=3最大值: " + Arrays.toString(maxSlidingWindow(slideArr, 3)));
    }
}