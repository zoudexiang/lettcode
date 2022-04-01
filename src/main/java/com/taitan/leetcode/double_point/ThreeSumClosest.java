package com.taitan.leetcode.double_point;

import java.util.Arrays;

/**
 * Copyright 2020-2030 邹德翔 All Rights Reserved.
 *
 * @Author dexiang.zou
 * @Date 2021/12/22 11:51
 * @Version 1.0.0
 *
 * Describe: 最接近的三数之和
 *
 * 给你一个长度为 n 的整数数组 nums 和 一个目标值 target。请你从 nums 中选出三个整数，使它们的和与 target 最接近
 *
 * 返回这三个数的和
 *
 * 假定每组输入只存在恰好一个解
 *
 * 示例 1：
 * 输入：nums = [-1,2,1,-4], target = 1
 * 输出：2
 * 解释：与 target 最接近的和是 2 (-1 + 2 + 1 = 2)
 *
 * 示例 2：
 * 输入：nums = [0,0,0], target = 1
 * 输出：0
 *  
 * 提示：
 * 3 <= nums.length <= 1000
 * -1000 <= nums[i] <= 1000
 * -104 <= target <= 104
 *
 * 来源：力扣（LeetCode）
 * 链接：https://leetcode-cn.com/problems/3sum-closest
 * 著作权归领扣网络所有。商业转载请联系官方授权，非商业转载请注明出处。
 */
public class ThreeSumClosest {

    public static void main(String[] args) {
//        int[] arr = {-3, 0, 1, 2};
//        int[] arr = {-1, -4, 1, 2};
        int[] arr = {0, 0, 0};

        System.out.println(threeSumClosest(arr, 1));
    }

    /**
     * 排序 -> 遍历 -> 对撞指针
     * 时间复杂度为 O(n^2)
     * 也可使用暴力求解, 时间复杂度为 O(n^3)
     * @param nums   [-1,2,1,-4]
     * @param target 1
     * @return
     */
    public static int threeSumClosest(int[] nums, int target) {

        int res = 0;

        int diff = Integer.MIN_VALUE;

        int last_res = Integer.MAX_VALUE;

        int result = 0;

        Arrays.sort(nums);

        for (int i = 0; i < nums.length - 2; i++) {

            int l = i + 1;
            int r = nums.length - 1;

            while (l < r) {

                res = nums[i]+ nums[l] + nums[r];

                diff = Math.abs(target - res);

                if (diff == 0) {
                    return res;
                }

                if (res > target) {
                    r--;
                }

                if (res < target) {
                    l++;
                }

                if (diff < last_res) {
                    last_res = diff;
                    result = res;
                }
            }
        }

        return result;
    }
}
