package org.algorithms;

import java.util.*;

/**
 * 经典高频面试题
 */
public class InterviewQuestions {

    /**
     * 1. 两数之和（哈希表法）
     */
    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }
            map.put(nums[i], i);
        }
        return new int[]{-1, -1};
    }

    /**
     * 2. 买卖股票最佳时机（只能买卖一次）
     */
    public static int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;
        for (int price : prices) {
            minPrice = Math.min(minPrice, price);
            maxProfit = Math.max(maxProfit, price - minPrice);
        }
        return maxProfit;
    }

    /**
     * 3. 买卖股票最佳时机（可以买卖多次）
     */
    public static int maxProfitMultiple(int[] prices) {
        int profit = 0;
        for (int i = 1; i < prices.length; i++) {
            if (prices[i] > prices[i - 1]) {
                profit += prices[i] - prices[i - 1];
            }
        }
        return profit;
    }

    /**
     * 4. 合并区间
     */
    public static int[][] mergeIntervals(int[][] intervals) {
        if (intervals.length <= 1) return intervals;

        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        List<int[]> result = new ArrayList<>();

        int[] current = intervals[0];
        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] <= current[1]) {
                current[1] = Math.max(current[1], intervals[i][1]);
            } else {
                result.add(current);
                current = intervals[i];
            }
        }
        result.add(current);
        return result.toArray(new int[result.size()][]);
    }

    /**
     * 5. 螺旋矩阵
     */
    public static List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> result = new ArrayList<>();
        if (matrix.length == 0) return result;

        int top = 0, bottom = matrix.length - 1;
        int left = 0, right = matrix[0].length - 1;

        while (top <= bottom && left <= right) {
            // 向右
            for (int j = left; j <= right; j++) result.add(matrix[top][j]);
            top++;
            // 向下
            for (int i = top; i <= bottom; i++) result.add(matrix[i][right]);
            right--;
            // 向左
            if (top <= bottom) {
                for (int j = right; j >= left; j--) result.add(matrix[bottom][j]);
                bottom--;
            }
            // 向上
            if (left <= right) {
                for (int i = bottom; i >= top; i--) result.add(matrix[i][left]);
                left++;
            }
        }
        return result;
    }

    /**
     * 6. 旋转图像（顺时针90度）
     */
    public static void rotateMatrix(int[][] matrix) {
        int n = matrix.length;
        // 先转置
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
        // 再翻转每一行
        for (int i = 0; i < n; i++) {
            int left = 0, right = n - 1;
            while (left < right) {
                int temp = matrix[i][left];
                matrix[i][left] = matrix[i][right];
                matrix[i][right] = temp;
                left++;
                right--;
            }
        }
    }

    /**
     * 7. 岛屿数量
     */
    public static int numIslands(char[][] grid) {
        int count = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == '1') {
                    count++;
                    dfsIsland(grid, i, j);
                }
            }
        }
        return count;
    }

    private static void dfsIsland(char[][] grid, int i, int j) {
        if (i < 0 || i >= grid.length || j < 0 || j >= grid[0].length || grid[i][j] != '1') {
            return;
        }
        grid[i][j] = '0';  // 标记为已访问
        dfsIsland(grid, i + 1, j);
        dfsIsland(grid, i - 1, j);
        dfsIsland(grid, i, j + 1);
        dfsIsland(grid, i, j - 1);
    }

    /**
     * 8. 课程表（拓扑排序判断环）
     */
    public static boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph = new ArrayList<>();
        int[] inDegree = new int[numCourses];

        for (int i = 0; i < numCourses; i++) {
            graph.add(new ArrayList<>());
        }

        for (int[] pre : prerequisites) {
            graph.get(pre[1]).add(pre[0]);
            inDegree[pre[0]]++;
        }

        Queue<Integer> queue = new java.util.LinkedList<>();
        for (int i = 0; i < numCourses; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }

        int count = 0;
        while (!queue.isEmpty()) {
            int course = queue.poll();
            count++;
            for (int next : graph.get(course)) {
                if (--inDegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }
        return count == numCourses;
    }

    /**
     * 9. 最大矩形（直方图中）
     */
    public static int largestRectangleArea(int[] heights) {
        Stack<Integer> stack = new Stack<>();
        int maxArea = 0;
        int[] extended = Arrays.copyOf(heights, heights.length + 1);

        for (int i = 0; i < extended.length; i++) {
            while (!stack.isEmpty() && extended[stack.peek()] > extended[i]) {
                int height = extended[stack.pop()];
                int width = stack.isEmpty() ? i : i - stack.peek() - 1;
                maxArea = Math.max(maxArea, height * width);
            }
            stack.push(i);
        }
        return maxArea;
    }

    /**
     * 10. 数组中的第K个最大元素（快速选择）
     */
    public static int findKthLargest(int[] nums, int k) {
        return quickSelect(nums, 0, nums.length - 1, nums.length - k);
    }

    private static int quickSelect(int[] nums, int left, int right, int k) {
        if (left == right) return nums[left];

        int pivotIdx = partition(nums, left, right);
        if (pivotIdx == k) {
            return nums[k];
        } else if (pivotIdx < k) {
            return quickSelect(nums, pivotIdx + 1, right, k);
        } else {
            return quickSelect(nums, left, pivotIdx - 1, k);
        }
    }

    private static int partition(int[] nums, int left, int right) {
        int pivot = nums[right];
        int i = left;
        for (int j = left; j < right; j++) {
            if (nums[j] < pivot) {
                swap(nums, i, j);
                i++;
            }
        }
        swap(nums, i, right);
        return i;
    }

    private static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    /**
     * 11. LRU缓存机制
     */
    static class LRUCache {
        private int capacity;
        private LinkedHashMap<Integer, Integer> cache;

        public LRUCache(int capacity) {
            this.capacity = capacity;
            this.cache = new LinkedHashMap<>(capacity, 0.75f, true);
        }

        public int get(int key) {
            return cache.getOrDefault(key, -1);
        }

        public void put(int key, int value) {
            cache.put(key, value);
            if (cache.size() > capacity) {
                cache.remove(cache.keySet().iterator().next());
            }
        }
    }

    public static void main(String[] args) {
        // 两数之和
        System.out.println("=== 两数之和 ===");
        int[] nums = {2, 7, 11, 15};
        System.out.println("数组: " + Arrays.toString(nums) + ", 目标: 9");
        System.out.println("索引: " + Arrays.toString(twoSum(nums, 9)));

        // 买卖股票
        System.out.println("\n=== 买卖股票 ===");
        int[] prices = {7, 1, 5, 3, 6, 4};
        System.out.println("价格: " + Arrays.toString(prices));
        System.out.println("最大利润(一次): " + maxProfit(prices));
        System.out.println("最大利润(多次): " + maxProfitMultiple(prices));

        // 合并区间
        System.out.println("\n=== 合并区间 ===");
        int[][] intervals = {{1, 3}, {2, 6}, {8, 10}, {15, 18}};
        System.out.println("合并后: " + Arrays.deepToString(mergeIntervals(intervals)));

        // 螺旋矩阵
        System.out.println("\n=== 螺旋矩阵 ===");
        int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        System.out.println("螺旋顺序: " + spiralOrder(matrix));

        // 岛屿数量
        System.out.println("\n=== 岛屿数量 ===");
        char[][] grid = {
            {'1', '1', '0', '0', '0'},
            {'1', '1', '0', '0', '0'},
            {'0', '0', '1', '0', '0'},
            {'0', '0', '0', '1', '1'}
        };
        System.out.println("岛屿数量: " + numIslands(grid));

        // 第K大元素
        System.out.println("\n=== 第K大元素 ===");
        int[] arr = {3, 2, 1, 5, 6, 4};
        System.out.println("数组: " + Arrays.toString(arr));
        System.out.println("第2大元素: " + findKthLargest(arr, 2));

        // 最大矩形
        System.out.println("\n=== 最大矩形 ===");
        int[] heights = {2, 1, 5, 6, 2, 3};
        System.out.println("高度: " + Arrays.toString(heights));
        System.out.println("最大面积: " + largestRectangleArea(heights));
    }
}