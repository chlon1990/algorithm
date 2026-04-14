package org.algorithms;

import java.util.*;

/**
 * 双指针技巧
 * 常用于数组、链表、字符串问题
 */
public class TwoPointers {

    /**
     * 1. 两数之和（有序数组）
     * 时间复杂度：O(n)
     */
    public static int[] twoSum(int[] nums, int target) {
        int left = 0, right = nums.length - 1;
        while (left < right) {
            int sum = nums[left] + nums[right];
            if (sum == target) {
                return new int[]{left, right};
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
        return new int[]{-1, -1};
    }

    /**
     * 2. 三数之和
     * 找出所有和为0的三元组
     */
    public static List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);

        for (int i = 0; i < nums.length - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) continue;  // 去重

            int left = i + 1, right = nums.length - 1;
            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                if (sum == 0) {
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    while (left < right && nums[left] == nums[left + 1]) left++;
                    while (left < right && nums[right] == nums[right - 1]) right--;
                    left++;
                    right--;
                } else if (sum < 0) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return result;
    }

    /**
     * 3. 四数之和
     */
    public static List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);

        for (int i = 0; i < nums.length - 3; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) continue;

            for (int j = i + 1; j < nums.length - 2; j++) {
                if (j > i + 1 && nums[j] == nums[j - 1]) continue;

                int left = j + 1, right = nums.length - 1;
                while (left < right) {
                    long sum = (long)nums[i] + nums[j] + nums[left] + nums[right];
                    if (sum == target) {
                        result.add(Arrays.asList(nums[i], nums[j], nums[left], nums[right]));
                        while (left < right && nums[left] == nums[left + 1]) left++;
                        while (left < right && nums[right] == nums[right - 1]) right--;
                        left++;
                        right--;
                    } else if (sum < target) {
                        left++;
                    } else {
                        right--;
                    }
                }
            }
        }
        return result;
    }

    /**
     * 4. 盛最多水的容器
     */
    public static int maxArea(int[] height) {
        int left = 0, right = height.length - 1;
        int maxArea = 0;

        while (left < right) {
            int area = Math.min(height[left], height[right]) * (right - left);
            maxArea = Math.max(maxArea, area);

            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }
        return maxArea;
    }

    /**
     * 5. 接雨水
     */
    public static int trap(int[] height) {
        if (height.length < 3) return 0;

        int left = 0, right = height.length - 1;
        int leftMax = height[left], rightMax = height[right];
        int water = 0;

        while (left < right) {
            if (leftMax < rightMax) {
                left++;
                leftMax = Math.max(leftMax, height[left]);
                water += leftMax - height[left];
            } else {
                right--;
                rightMax = Math.max(rightMax, height[right]);
                water += rightMax - height[right];
            }
        }
        return water;
    }

    /**
     * 6. 移除元素（原地修改）
     */
    public static int removeElement(int[] nums, int val) {
        int slow = 0;
        for (int fast = 0; fast < nums.length; fast++) {
            if (nums[fast] != val) {
                nums[slow++] = nums[fast];
            }
        }
        return slow;
    }

    /**
     * 7. 移动零（保持相对顺序）
     */
    public static void moveZeroes(int[] nums) {
        int slow = 0;
        for (int fast = 0; fast < nums.length; fast++) {
            if (nums[fast] != 0) {
                int temp = nums[slow];
                nums[slow] = nums[fast];
                nums[fast] = temp;
                slow++;
            }
        }
    }

    /**
     * 8. 判断回文串
     */
    public static boolean isPalindrome(String s) {
        int left = 0, right = s.length() - 1;
        while (left < right) {
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) left++;
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) right--;
            if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    /**
     * 9. 最长无重复子串
     */
    public static int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> window = new HashMap<>();
        int left = 0, maxLen = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            if (window.containsKey(c) && window.get(c) >= left) {
                left = window.get(c) + 1;
            }
            window.put(c, right);
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }

    /**
     * 10. 滑动窗口最大值
     */
    public static int[] maxSlidingWindow(int[] nums, int k) {
        if (nums.length == 0) return new int[0];

        int[] result = new int[nums.length - k + 1];
        Deque<Integer> deque = new java.util.LinkedList<>();

        for (int i = 0; i < nums.length; i++) {
            // 移除窗口外的元素
            while (!deque.isEmpty() && deque.peekFirst() < i - k + 1) {
                deque.pollFirst();
            }
            // 移除比当前元素小的（它们不可能是最大值）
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
        // 两数之和
        System.out.println("=== 两数之和 ===");
        int[] nums1 = {2, 7, 11, 15};
        System.out.println("数组: " + Arrays.toString(nums1) + ", 目标: 9");
        System.out.println("结果索引: " + Arrays.toString(twoSum(nums1, 9)));

        // 三数之和
        System.out.println("\n=== 三数之和 ===");
        int[] nums2 = {-1, 0, 1, 2, -1, -4};
        System.out.println("数组: " + Arrays.toString(nums2));
        System.out.println("三数之和为0: " + threeSum(nums2));

        // 盛最多水
        System.out.println("\n=== 盛最多水 ===");
        int[] height = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        System.out.println("高度: " + Arrays.toString(height));
        System.out.println("最大面积: " + maxArea(height));

        // 接雨水
        System.out.println("\n=== 接雨水 ===");
        int[] rain = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
        System.out.println("高度: " + Arrays.toString(rain));
        System.out.println("接雨水量: " + trap(rain));

        // 移动零
        System.out.println("\n=== 移动零 ===");
        int[] zeros = {0, 1, 0, 3, 12};
        moveZeroes(zeros);
        System.out.println("移动后: " + Arrays.toString(zeros));

        // 最长无重复子串
        System.out.println("\n=== 最长无重复子串 ===");
        System.out.println("'abcabcbb': " + lengthOfLongestSubstring("abcabcbb"));
        System.out.println("'pwwkew': " + lengthOfLongestSubstring("pwwkew"));

        // 滑动窗口最大值
        System.out.println("\n=== 滑动窗口最大值 ===");
        int[] slide = {1, 3, -1, -3, 5, 3, 6, 7};
        System.out.println("数组: " + Arrays.toString(slide) + ", k=3");
        System.out.println("结果: " + Arrays.toString(maxSlidingWindow(slide, 3)));
    }
}