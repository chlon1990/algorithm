package org.algorithms;

import java.util.*;

/**
 * 回溯算法经典问题
 */
public class Backtracking {

    /**
     * 1. 全排列
     */
    public static List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(nums, new ArrayList<>(), result, new boolean[nums.length]);
        return result;
    }

    private static void backtrack(int[] nums, List<Integer> path,
                                  List<List<Integer>> result, boolean[] used) {
        if (path.size() == nums.length) {
            result.add(new ArrayList<>(path));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (used[i]) continue;
            used[i] = true;
            path.add(nums[i]);
            backtrack(nums, path, result, used);
            path.remove(path.size() - 1);
            used[i] = false;
        }
    }

    /**
     * 2. 全排列II（含重复元素）
     */
    public static List<List<Integer>> permuteUnique(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);
        backtrackUnique(nums, new ArrayList<>(), result, new boolean[nums.length]);
        return result;
    }

    private static void backtrackUnique(int[] nums, List<Integer> path,
                                        List<List<Integer>> result, boolean[] used) {
        if (path.size() == nums.length) {
            result.add(new ArrayList<>(path));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (used[i]) continue;
            if (i > 0 && nums[i] == nums[i - 1] && !used[i - 1]) continue;
            used[i] = true;
            path.add(nums[i]);
            backtrackUnique(nums, path, result, used);
            path.remove(path.size() - 1);
            used[i] = false;
        }
    }

    /**
     * 3. 组合
     */
    public static List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> result = new ArrayList<>();
        combineHelper(n, k, 1, new ArrayList<>(), result);
        return result;
    }

    private static void combineHelper(int n, int k, int start,
                                      List<Integer> path, List<List<Integer>> result) {
        if (path.size() == k) {
            result.add(new ArrayList<>(path));
            return;
        }
        for (int i = start; i <= n - (k - path.size()) + 1; i++) {
            path.add(i);
            combineHelper(n, k, i + 1, path, result);
            path.remove(path.size() - 1);
        }
    }

    /**
     * 4. 组合总和
     */
    public static List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(candidates);
        combinationSumHelper(candidates, target, 0, new ArrayList<>(), result);
        return result;
    }

    private static void combinationSumHelper(int[] candidates, int target, int start,
                                             List<Integer> path, List<List<Integer>> result) {
        if (target == 0) {
            result.add(new ArrayList<>(path));
            return;
        }
        for (int i = start; i < candidates.length && candidates[i] <= target; i++) {
            path.add(candidates[i]);
            combinationSumHelper(candidates, target - candidates[i], i, path, result);
            path.remove(path.size() - 1);
        }
    }

    /**
     * 5. 子集
     */
    public static List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        subsetsHelper(nums, 0, new ArrayList<>(), result);
        return result;
    }

    private static void subsetsHelper(int[] nums, int start,
                                      List<Integer> path, List<List<Integer>> result) {
        result.add(new ArrayList<>(path));
        for (int i = start; i < nums.length; i++) {
            path.add(nums[i]);
            subsetsHelper(nums, i + 1, path, result);
            path.remove(path.size() - 1);
        }
    }

    /**
     * 6. N皇后问题
     */
    public static List<List<String>> solveNQueens(int n) {
        List<List<String>> result = new ArrayList<>();
        char[][] board = new char[n][n];
        for (char[] row : board) Arrays.fill(row, '.');
        solveNQueensHelper(board, 0, result);
        return result;
    }

    private static void solveNQueensHelper(char[][] board, int row, List<List<String>> result) {
        if (row == board.length) {
            result.add(constructBoard(board));
            return;
        }
        for (int col = 0; col < board.length; col++) {
            if (isValidQueen(board, row, col)) {
                board[row][col] = 'Q';
                solveNQueensHelper(board, row + 1, result);
                board[row][col] = '.';
            }
        }
    }

    private static boolean isValidQueen(char[][] board, int row, int col) {
        // 检查列
        for (int i = 0; i < row; i++) {
            if (board[i][col] == 'Q') return false;
        }
        // 检查左上对角线
        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 'Q') return false;
        }
        // 检查右上对角线
        for (int i = row - 1, j = col + 1; i >= 0 && j < board.length; i--, j++) {
            if (board[i][j] == 'Q') return false;
        }
        return true;
    }

    private static List<String> constructBoard(char[][] board) {
        List<String> result = new ArrayList<>();
        for (char[] row : board) {
            result.add(new String(row));
        }
        return result;
    }

    /**
     * 7. 括号生成
     */
    public static List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        generateParenthesisHelper(n, n, new StringBuilder(), result);
        return result;
    }

    private static void generateParenthesisHelper(int left, int right,
                                                   StringBuilder path, List<String> result) {
        if (left == 0 && right == 0) {
            result.add(path.toString());
            return;
        }
        if (left > 0) {
            path.append('(');
            generateParenthesisHelper(left - 1, right, path, result);
            path.deleteCharAt(path.length() - 1);
        }
        if (right > left) {
            path.append(')');
            generateParenthesisHelper(left, right - 1, path, result);
            path.deleteCharAt(path.length() - 1);
        }
    }

    /**
     * 8. 电话号码字母组合
     */
    public static List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();
        if (digits == null || digits.length() == 0) return result;

        String[] mapping = {"", "", "abc", "def", "ghi", "jkl",
                           "mno", "pqrs", "tuv", "wxyz"};
        letterCombinationsHelper(digits, 0, new StringBuilder(), result, mapping);
        return result;
    }

    private static void letterCombinationsHelper(String digits, int index,
                                                  StringBuilder path, List<String> result, String[] mapping) {
        if (index == digits.length()) {
            result.add(path.toString());
            return;
        }
        String letters = mapping[digits.charAt(index) - '0'];
        for (char c : letters.toCharArray()) {
            path.append(c);
            letterCombinationsHelper(digits, index + 1, path, result, mapping);
            path.deleteCharAt(path.length() - 1);
        }
    }

    /**
     * 9. 单词搜索
     */
    public static boolean exist(char[][] board, String word) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (dfs(board, word, i, j, 0)) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean dfs(char[][] board, String word, int i, int j, int index) {
        if (index == word.length()) return true;
        if (i < 0 || i >= board.length || j < 0 || j >= board[0].length) return false;
        if (board[i][j] != word.charAt(index)) return false;

        char temp = board[i][j];
        board[i][j] = '#';  // 标记已访问
        boolean found = dfs(board, word, i + 1, j, index + 1) ||
                       dfs(board, word, i - 1, j, index + 1) ||
                       dfs(board, word, i, j + 1, index + 1) ||
                       dfs(board, word, i, j - 1, index + 1);
        board[i][j] = temp;  // 恢复
        return found;
    }

    /**
     * 10. 分割回文串
     */
    public static List<List<String>> partition(String s) {
        List<List<String>> result = new ArrayList<>();
        partitionHelper(s, 0, new ArrayList<>(), result);
        return result;
    }

    private static void partitionHelper(String s, int start,
                                        List<String> path, List<List<String>> result) {
        if (start == s.length()) {
            result.add(new ArrayList<>(path));
            return;
        }
        for (int end = start + 1; end <= s.length(); end++) {
            String substr = s.substring(start, end);
            if (isPalindrome(substr)) {
                path.add(substr);
                partitionHelper(s, end, path, result);
                path.remove(path.size() - 1);
            }
        }
    }

    private static boolean isPalindrome(String s) {
        int left = 0, right = s.length() - 1;
        while (left < right) {
            if (s.charAt(left++) != s.charAt(right--)) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        // 全排列
        System.out.println("=== 全排列 ===");
        int[] nums1 = {1, 2, 3};
        System.out.println("输入: " + Arrays.toString(nums1));
        System.out.println("全排列: " + permute(nums1));

        // 组合
        System.out.println("\n=== 组合 ===");
        System.out.println("C(4, 2): " + combine(4, 2));

        // 组合总和
        System.out.println("\n=== 组合总和 ===");
        int[] candidates = {2, 3, 6, 7};
        System.out.println("candidates: " + Arrays.toString(candidates) + ", target: 7");
        System.out.println("结果: " + combinationSum(candidates, 7));

        // 子集
        System.out.println("\n=== 子集 ===");
        int[] nums2 = {1, 2, 3};
        System.out.println("输入: " + Arrays.toString(nums2));
        System.out.println("子集: " + subsets(nums2));

        // N皇后
        System.out.println("\n=== N皇后(4) ===");
        List<List<String>> queens = solveNQueens(4);
        System.out.println("共有 " + queens.size() + " 种解法");

        // 括号生成
        System.out.println("\n=== 括号生成(3) ===");
        System.out.println(generateParenthesis(3));

        // 电话号码字母组合
        System.out.println("\n=== 电话号码字母组合 ===");
        System.out.println("'23' -> " + letterCombinations("23"));

        // 单词搜索
        System.out.println("\n=== 单词搜索 ===");
        char[][] board = {
            {'A', 'B', 'C', 'E'},
            {'S', 'F', 'C', 'S'},
            {'A', 'D', 'E', 'E'}
        };
        System.out.println("搜索 'ABCCED': " + exist(board, "ABCCED"));
        System.out.println("搜索 'SEE': " + exist(board, "SEE"));
        System.out.println("搜索 'ABCB': " + exist(board, "ABCB"));
    }
}