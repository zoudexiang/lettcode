package com.taitan.leetcode.hard;

/**
 * Copyright 2020-2030 邹德翔 All Rights Reserved.
 *
 * @Author dexiang.zou
 * @Date 2022/1/19 14:43
 * @Version 1.0.0
 *
 * Describe: 柱状图中最大的矩形
 *
 * 给定 n 个非负整数，用来表示柱状图中各个柱子的高度。每个柱子彼此相邻，且宽度为 1
 *
 * 求在该柱状图中，能够勾勒出来的矩形的最大面积
 *
 * 示例 1
 * 输入：heights = [2,1,5,6,2,3]
 * 输出：10
 * 解释：最大的矩形为图中红色区域，面积为 10
 *
 */
public class LargestRectangleArea {

    public static void main(String[] args) {

        int[] arr = {2, 1, 5, 6, 2, 3};
        System.out.println(largestRectangleArea(arr));
    }

    /**
     *
     * @param heights
     * @return
     */
    public static int largestRectangleArea(int[] heights) {

        int max = heights[0];

        // 左边最小
        int min_l = heights[0];

        for (int i = 0; i < heights.length; i++) {

            int min_r = 0;



        }
        return max;
    }
}
