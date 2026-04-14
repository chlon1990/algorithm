package org.algorithms;

/**
 * 二分查找算法
 * 时间复杂度：O(log n)
 * 前提：数组必须有序
 */
public class BinarySearch {

    /**
     * 标准二分查找 - 查找目标值
     * @return 目标值索引，不存在返回-1
     */
    public static int search(int[] arr, int target) {
        int left = 0, right = arr.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;  // 防止溢出
            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }

    /**
     * 查找第一个等于目标值的元素（左边界）
     */
    public static int findFirstEqual(int[] arr, int target) {
        int left = 0, right = arr.length - 1;
        int result = -1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == target) {
                result = mid;
                right = mid - 1;  // 继续向左查找
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return result;
    }

    /**
     * 查找最后一个等于目标值的元素（右边界）
     */
    public static int findLastEqual(int[] arr, int target) {
        int left = 0, right = arr.length - 1;
        int result = -1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == target) {
                result = mid;
                left = mid + 1;  // 继续向右查找
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return result;
    }

    /**
     * 查找第一个大于等于目标值的元素
     */
    public static int findFirstGreaterEqual(int[] arr, int target) {
        int left = 0, right = arr.length;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left < arr.length ? left : -1;
    }

    /**
     * 查找第一个小于等于目标值的元素
     */
    public static int findLastLessEqual(int[] arr, int target) {
        int left = 0, right = arr.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] <= target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return right >= 0 ? right : -1;
    }

    /**
     * 查找目标值应该插入的位置（保持有序）
     */
    public static int searchInsert(int[] arr, int target) {
        int left = 0, right = arr.length;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }

    /**
     * 旋转数组中的二分查找
     * 数组如：[4,5,6,7,0,1,2]
     */
    public static int searchRotated(int[] arr, int target) {
        int left = 0, right = arr.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == target) {
                return mid;
            }
            // 左半部分有序
            if (arr[left] <= arr[mid]) {
                if (target >= arr[left] && target < arr[mid]) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            }
            // 右半部分有序
            else {
                if (target > arr[mid] && target <= arr[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }
        return -1;
    }

    /**
     * 实数域二分查找（求平方根）
     */
    public static double sqrt(int num, double precision) {
        if (num < 0) return -1;
        if (num == 0 || num == 1) return num;

        double left = 0, right = num;
        while (right - left > precision) {
            double mid = left + (right - left) / 2;
            if (mid * mid < num) {
                left = mid;
            } else {
                right = mid;
            }
        }
        return (left + right) / 2;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 2, 3, 4, 5, 6, 7, 8, 9};

        System.out.println("数组: " + java.util.Arrays.toString(arr));
        System.out.println("查找2: " + search(arr, 2));
        System.out.println("第一个2的位置: " + findFirstEqual(arr, 2));
        System.out.println("最后一个2的位置: " + findLastEqual(arr, 2));
        System.out.println("第一个>=2的位置: " + findFirstGreaterEqual(arr, 2));
        System.out.println("最后一个<=2的位置: " + findLastLessEqual(arr, 2));
        System.out.println("插入2.5的位置: " + searchInsert(arr, (int)2.5));

        // 旋转数组测试
        int[] rotated = {4, 5, 6, 7, 0, 1, 2};
        System.out.println("\n旋转数组: " + java.util.Arrays.toString(rotated));
        System.out.println("查找0: " + searchRotated(rotated, 0));
        System.out.println("查找3: " + searchRotated(rotated, 3));

        // 平方根测试
        System.out.println("\nsqrt(2, 0.0001) = " + sqrt(2, 0.0001));
        System.out.println("sqrt(10, 0.0001) = " + sqrt(10, 0.0001));
    }
}