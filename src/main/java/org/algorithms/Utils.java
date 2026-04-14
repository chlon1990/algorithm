package org.algorithms;

import java.util.*;

/**
 * 常用工具类和技巧
 */
public class Utils {

    /**
     * ==================== 数组工具 ====================
     */

    // 打印数组
    public static void printArray(int[] arr) {
        System.out.println(Arrays.toString(arr));
    }

    // 打印二维数组
    public static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            System.out.println(Arrays.toString(row));
        }
    }

    // 数组反转
    public static void reverse(int[] arr) {
        int left = 0, right = arr.length - 1;
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }

    // 数组反转（指定范围）
    public static void reverse(int[] arr, int left, int right) {
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }

    // 数组旋转（右旋k位）
    public static void rotate(int[] arr, int k) {
        int n = arr.length;
        k = k % n;
        reverse(arr, 0, n - 1);
        reverse(arr, 0, k - 1);
        reverse(arr, k, n - 1);
    }

    // 交换元素
    public static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    // 找最大值索引
    public static int indexOfMax(int[] arr) {
        int maxIdx = 0;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > arr[maxIdx]) {
                maxIdx = i;
            }
        }
        return maxIdx;
    }

    // 找最小值索引
    public static int indexOfMin(int[] arr) {
        int minIdx = 0;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[minIdx]) {
                minIdx = i;
            }
        }
        return minIdx;
    }

    /**
     * ==================== 数学工具 ====================
     */

    // 阶乘
    public static long factorial(int n) {
        if (n <= 1) return 1;
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    // 组合数 C(n, k)
    public static long combination(int n, int k) {
        if (k > n || k < 0) return 0;
        if (k == 0 || k == n) return 1;

        k = Math.min(k, n - k);
        long result = 1;
        for (int i = 0; i < k; i++) {
            result = result * (n - i) / (i + 1);
        }
        return result;
    }

    // 排列数 P(n, k)
    public static long permutation(int n, int k) {
        if (k > n || k < 0) return 0;
        long result = 1;
        for (int i = 0; i < k; i++) {
            result *= (n - i);
        }
        return result;
    }

    // 判断素数
    public static boolean isPrime(long n) {
        if (n < 2) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;
        for (long i = 3; i * i <= n; i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }

    // 最大公约数
    public static long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    // 最小公倍数
    public static long lcm(long a, long b) {
        return a / gcd(a, b) * b;
    }

    // 快速幂
    public static long fastPower(long base, long exp) {
        long result = 1;
        while (exp > 0) {
            if ((exp & 1) == 1) {
                result *= base;
            }
            base *= base;
            exp >>= 1;
        }
        return result;
    }

    /**
     * ==================== 字符串工具 ====================
     */

    // 反转字符串
    public static String reverse(String s) {
        return new StringBuilder(s).reverse().toString();
    }

    // 判断是否为回文
    public static boolean isPalindrome(String s) {
        return s.equals(reverse(s));
    }

    // 统计字符频率
    public static Map<Character, Integer> charFrequency(String s) {
        Map<Character, Integer> freq = new HashMap<>();
        for (char c : s.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }
        return freq;
    }

    /**
     * ==================== 集合工具 ====================
     */

    // 数组转List
    public static List<Integer> arrayToList(int[] arr) {
        List<Integer> list = new ArrayList<>();
        for (int num : arr) {
            list.add(num);
        }
        return list;
    }

    // List转数组
    public static int[] listToArray(List<Integer> list) {
        return list.stream().mapToInt(i -> i).toArray();
    }

    // 数组去重
    public static int[] distinct(int[] arr) {
        return Arrays.stream(arr).distinct().toArray();
    }

    // 生成随机数组
    public static int[] generateRandomArray(int size, int min, int max) {
        Random random = new Random();
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = random.nextInt(max - min + 1) + min;
        }
        return arr;
    }

    // 判断数组是否有序
    public static boolean isSorted(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[i - 1]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        // 数组工具测试
        System.out.println("=== 数组工具 ===");
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println("原数组: " + Arrays.toString(arr));
        rotate(arr, 2);
        System.out.println("右旋2位: " + Arrays.toString(arr));

        // 数学工具测试
        System.out.println("\n=== 数学工具 ===");
        System.out.println("5! = " + factorial(5));
        System.out.println("C(10, 3) = " + combination(10, 3));
        System.out.println("P(10, 3) = " + permutation(10, 3));
        System.out.println("17 是素数: " + isPrime(17));
        System.out.println("gcd(48, 18) = " + gcd(48, 18));
        System.out.println("lcm(12, 18) = " + lcm(12, 18));
        System.out.println("2^10 = " + fastPower(2, 10));

        // 字符串工具测试
        System.out.println("\n=== 字符串工具 ===");
        System.out.println("反转 'hello': " + reverse("hello"));
        System.out.println("'aba' 是回文: " + isPalindrome("aba"));
        System.out.println("'hello' 字符频率: " + charFrequency("hello"));

        // 随机数组
        System.out.println("\n=== 随机数组 ===");
        System.out.println("随机数组: " + Arrays.toString(generateRandomArray(10, 1, 100)));
    }
}