package com.taitan.leetcode.double_point;

/**
 * Copyright 2020-2030 邹德翔 All Rights Reserved.
 *
 * @Author dexiang.zou
 * @Date 2021/12/22 17:56
 * @Version 1.0.0
 *
 * Describe: 盛最多水的容器 - 双指针解法
 *
 * 给你 n 个非负整数 a1，a2，...，an，每个数代表坐标中的一个点 (i, ai) 。在坐标内画 n 条垂直线，垂直线 i 的两个端点分别为 (i, ai) 和 (i, 0) 。找出其中的两条线，使得它们与 x 轴共同构成的容器可以容纳最多的水。
 *
 * 说明：你不能倾斜容器。
 *
 * 示例 1：
 * 输入：[1,8,6,2,5,4,8,3,7]
 * 输出：49
 * 解释：图中垂直线代表输入数组 [1,8,6,2,5,4,8,3,7]。在此情况下，容器能够容纳水（表示为蓝色部分）的最大值为 49。
 *
 * 示例 2：
 * 输入：height = [1,1]
 * 输出：1
 *
 * 示例 3：
 * 输入：height = [4,3,2,1,4]
 * 输出：16
 *
 * 示例 4：
 * 输入：height = [1,2,1]
 * 输出：2
 * 提示：
 *
 * n == height.length
 * 2 <= n <= 105
 * 0 <= height[i] <= 104
 *
 * 来源：力扣（LeetCode）
 * 链接：https://leetcode-cn.com/problems/container-with-most-water
 * 著作权归领扣网络所有。商业转载请联系官方授权，非商业转载请注明出处。
 */
public class MaxArea {

    public static void main(String[] args) {

        int[] arr = {4,3,2,1,4};
//        int[] arr = {1,8,6,2,5,4,8,3,7};
        System.out.println(maxArea(arr));
    }

    /**
     * 双指针解法 时间复杂度 O(n)
     * @param height
     * @return
     */
    public static int maxArea(int[] height) {

        int area = 0;

        int left = 0;
        int right = height.length - 1;

        int size = 0;

        for (int i = 0; i < height.length; i++) {

            if (left > right) {
                return area;
            }

            int min_val = Math.min(height[left], height[right]);

            size = right - left;

            if (min_val * size > area) {
                area = min_val * size;
            }

            if (min_val == height[left]) {
                left++;
            } else {
                right--;
            }
        }

        return area;
    }
}
