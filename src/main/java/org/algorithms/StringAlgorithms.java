package org.algorithms;

/**
 * 字符串算法集合
 */
public class StringAlgorithms {

    /**
     * 1. 字符串哈希（用于快速比较子串）
     * Rabin-Karp 滚动哈希
     */
    static class StringHash {
        private static final long BASE = 131;
        private static final long MOD = 1_000_000_007;

        private long[] hash;
        private long[] power;
        private int n;

        public StringHash(String s) {
            n = s.length();
            hash = new long[n + 1];
            power = new long[n + 1];
            power[0] = 1;

            for (int i = 0; i < n; i++) {
                hash[i + 1] = (hash[i] * BASE + s.charAt(i)) % MOD;
                power[i + 1] = (power[i] * BASE) % MOD;
            }
        }

        public long getHash(int l, int r) {
            return (hash[r] - hash[l] * power[r - l] % MOD + MOD) % MOD;
        }
    }

    /**
     * 2. KMP算法 - 子串匹配
     * 时间复杂度：O(n + m)
     */
    public static int kmpSearch(String text, String pattern) {
        int n = text.length(), m = pattern.length();
        if (m == 0) return 0;

        // 构建next数组
        int[] next = new int[m];
        for (int i = 1, j = 0; i < m; i++) {
            while (j > 0 && pattern.charAt(i) != pattern.charAt(j)) {
                j = next[j - 1];
            }
            if (pattern.charAt(i) == pattern.charAt(j)) {
                j++;
            }
            next[i] = j;
        }

        // 匹配
        for (int i = 0, j = 0; i < n; i++) {
            while (j > 0 && text.charAt(i) != pattern.charAt(j)) {
                j = next[j - 1];
            }
            if (text.charAt(i) == pattern.charAt(j)) {
                j++;
            }
            if (j == m) {
                return i - m + 1;  // 找到匹配
            }
        }
        return -1;
    }

    /**
     * 3. Manacher算法 - 最长回文子串
     * 时间复杂度：O(n)
     */
    public static String manacher(String s) {
        if (s == null || s.length() == 0) return "";

        // 预处理，添加分隔符
        StringBuilder sb = new StringBuilder("#");
        for (char c : s.toCharArray()) {
            sb.append(c).append("#");
        }
        String t = sb.toString();

        int n = t.length();
        int[] p = new int[n];  // 回文半径
        int center = 0, maxRight = 0;
        int maxLen = 0, maxCenter = 0;

        for (int i = 0; i < n; i++) {
            int mirror = 2 * center - i;
            if (i < maxRight) {
                p[i] = Math.min(maxRight - i, p[mirror]);
            }

            // 中心扩展
            int left = i - p[i] - 1;
            int right = i + p[i] + 1;
            while (left >= 0 && right < n && t.charAt(left) == t.charAt(right)) {
                p[i]++;
                left--;
                right++;
            }

            // 更新center和maxRight
            if (i + p[i] > maxRight) {
                center = i;
                maxRight = i + p[i];
            }

            // 更新最大回文
            if (p[i] > maxLen) {
                maxLen = p[i];
                maxCenter = i;
            }
        }

        int start = (maxCenter - maxLen) / 2;
        return s.substring(start, start + maxLen);
    }

    /**
     * 4. 字符串反转
     */
    public static String reverse(String s) {
        return new StringBuilder(s).reverse().toString();
    }

    /**
     * 5. 判断回文
     */
    public static boolean isPalindrome(String s) {
        int left = 0, right = s.length() - 1;
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    /**
     * 6. 最长公共前缀
     */
    public static String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) return "";

        String prefix = strs[0];
        for (int i = 1; i < strs.length; i++) {
            while (!strs[i].startsWith(prefix)) {
                prefix = prefix.substring(0, prefix.length() - 1);
                if (prefix.isEmpty()) return "";
            }
        }
        return prefix;
    }

    /**
     * 7. 判断括号是否有效
     */
    public static boolean isValidParentheses(String s) {
        java.util.Stack<Character> stack = new java.util.Stack<>();
        for (char c : s.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            } else {
                if (stack.isEmpty()) return false;
                char top = stack.pop();
                if ((c == ')' && top != '(') ||
                    (c == ']' && top != '[') ||
                    (c == '}' && top != '{')) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        // KMP测试
        System.out.println("=== KMP算法 ===");
        String text = "ABABDABACDABABCABAB";
        String pattern = "ABABCABAB";
        System.out.println("文本: " + text);
        System.out.println("模式: " + pattern);
        System.out.println("匹配位置: " + kmpSearch(text, pattern));

        // Manacher测试
        System.out.println("\n=== Manacher算法 ===");
        String s = "babad";
        System.out.println("字符串: " + s);
        System.out.println("最长回文子串: " + manacher(s));

        // 回文测试
        System.out.println("\n=== 回文判断 ===");
        System.out.println("aba是回文: " + isPalindrome("aba"));
        System.out.println("abc是回文: " + isPalindrome("abc"));

        // 最长公共前缀
        System.out.println("\n=== 最长公共前缀 ===");
        String[] strs = {"flower", "flow", "flight"};
        System.out.println("字符串组: " + java.util.Arrays.toString(strs));
        System.out.println("最长公共前缀: " + longestCommonPrefix(strs));

        // 括号有效性
        System.out.println("\n=== 括号有效性 ===");
        System.out.println("()[]{} 有效: " + isValidParentheses("()[]{}"));
        System.out.println("([)] 有效: " + isValidParentheses("([)]"));
    }
}