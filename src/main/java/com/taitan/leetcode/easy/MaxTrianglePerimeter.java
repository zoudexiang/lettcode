package com.taitan.leetcode.easy;

import java.util.Arrays;

/**
 * Copyright 2020-2030 邹德翔 All Rights Reserved.
 *
 * @Author dexiang.zou
 * @Date 2021/12/11 17:58
 * @Version 1.0.0
 *
 * Describe: 最大三角形周长    贪心算法
 *
 * 给定由一些正数（代表长度）组成的数组 A，返回由其中三个长度组成的、面积不为零的三角形的最大周长。
 *
 * 如果不能形成任何面积不为零的三角形，返回 0。
 *
 *
 * 示例 1：
 * 输入：[2,1,2]
 * 输出：5
 *
 * 示例 2：
 * 输入：[1,2,1]
 * 输出：0
 *
 * 示例 3：
 * 输入：[3,2,3,4]
 * 输出：10
 *
 * 示例 4：
 * 输入：[3,6,2,3]
 * 输出：8
 */
public class MaxTrianglePerimeter {

    public static void main(String[] args) {

        int[] arr = {3,6,2,3};

        System.out.println(largestPerimeter(arr));;
    }

    /**
     * 时间复杂度 O(n)
     * @param nums
     * @return
     */
    public static int largestPerimeter(int[] nums) {

        if (nums == null || nums.length < 3) {
            return 0;
        }

        // O(n log n)
        Arrays.sort(nums);

        // O(n)
        for (int i = nums.length - 1; i >= 2; i--) {

            if (nums[i-1] + nums[i-2] > nums[i]) {
                return nums[i] + nums[i-1] + nums[i-2];
            }
        }

        return 0;
    }
}
