package com.taitan.leetcode.hard;

/**
 * Copyright 2020-2030 邹德翔 All Rights Reserved.
 *
 * @Author dexiang.zou
 * @Date 2021/12/22 14:26
 * @Version 1.0.0
 *
 * Describe: 接雨水
 *
 * 给定 n 个非负整数表示每个宽度为 1 的柱子的高度图，计算按此排列的柱子，下雨之后能接多少雨水
 *
 * 示例 1：
 * 输入：height = [0,1,0,2,1,0,1,3,2,1,2,1]
 * 输出：6
 * 解释：上面是由数组 [0,1,0,2,1,0,1,3,2,1,2,1] 表示的高度图，在这种情况下，可以接 6 个单位的雨水（蓝色部分表示雨水）
 *
 * 示例 2：
 * 输入：height = [4,2,0,3,2,5]
 * 输出：9
 *  
 * 提示：
 *
 * n == height.length
 * 1 <= n <= 2 * 104
 * 0 <= height[i] <= 105
 *
 * 来源：力扣（LeetCode）
 * 链接：https://leetcode-cn.com/problems/trapping-rain-water
 * 著作权归领扣网络所有。商业转载请联系官方授权，非商业转载请注明出处。
 */
public class GetRain {

    public static void main(String[] args) {

        int[] arr = {4,2,0,3,2,5};

        System.out.println(trap(arr));
    }

    /**
     * 时间复杂度 O(n^2)
     * 核心思想就是
     * @param height
     * @return
     */
    public static int trap(int[] height) {

        int max_l = height[0];

        int total = 0;

        for (int i = 1; i < height.length; i++) {

            // 维护左侧最大值
            if (height[i-1] > max_l)
                max_l = height[i-1];

            if (max_l <= 0) {
                max_l = height[i-1];
                continue;
            }

            int max_r = 0;

            // 计算当前轮询下标右侧最高
            for (int j = i+1; j < height.length; j++) {

                if (height[j] > max_r)
                    max_r = height[j];
            }

            // 一个下标能存多少水的标准为 Math.max(a, b) - Math.abs(a-b) - s
            int need = Math.max(max_l, max_r) - Math.abs(max_l - max_r) - height[i];

            if (need > 0) {
                total += need;
            }
        }
        return total;
    }
}
