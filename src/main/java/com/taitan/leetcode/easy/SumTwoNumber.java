package com.taitan.leetcode.easy;

import java.util.HashMap;

/**
 * Copyright 2020-2030 邹德翔 All Rights Reserved.
 *
 * @Author dexiang.zou
 * @Date 2021/12/7 17:17
 * @Version 1.0.0
 *
 * Describe: 两数之和
 *
 * 给定一个整数数组 nums 和一个整数目标值 target，请你在该数组中找出和为目标值 target 的那两个整数，并返回它们的数组下标。
 *
 * 你可以假设每种输入只会对应一个答案。但是，数组中同一个元素在答案里不能重复出现。
 *
 * 你可以按任意顺序返回答案。
 *
 * 示例 1：
 *
 * 输入：nums = [2,7,11,15], target = 9
 * 输出：[0,1]
 * 解释：因为 nums[0] + nums[1] == 9 ，返回 [0, 1] 。
 *
 * 示例 2：
 *
 * 输入：nums = [3,2,4], target = 6
 * 输出：[1,2]
 * 示例 3：
 *
 * 输入：nums = [3,3], target = 6
 * 输出：[0,1]
 *  
 *
 * 提示：
 *
 * 2 <= nums.length <= 104
 * -109 <= nums[i] <= 109
 * -109 <= target <= 109
 * 只会存在一个有效答案
 *
 * 进阶：你可以想出一个时间复杂度小于 O(n^2) 的算法吗？
 *
 * 时间复杂度：O(1) < O(log n) < O(n) < O(n log n) < O(n^2) < O(n^3) < O(2^n) < O(n!) < O(n^n)
 */
public class SumTwoNumber {

    public static void main(String[] args) {
        int[] arr = {3, 2, 4};
        int[] result = twoSum2(arr, 6);
        System.out.println(result.length);
        System.out.println(result[0]);
        System.out.println(result[1]);
    }

    /**
     * 时间复杂度为 O(n^2)
     * @param nums    输入数组
     * @param target  目标值
     * @return
     */
    public static int[] twoSum1(int[] nums, int target) {
        int[] t = new int[2];
        // 长度 n -> 4 + 3 + 2 + 1
        for (int i = 0; i < nums.length - 1; i++) {
            for (int j = i+1; j < nums.length; j++) {
                // (n-1) * (n-1) = n^2 - 2n + 1 = 16
                if (nums[i] + nums[j] == target){
                    t[0]=i;
                    t[1]=j;
                }
            }
        }
        return t;
    }

    /**
     * 时间复杂度 O(n)
     * @param nums    {3, 2, 4}
     * @param target  6
     * @return
     */
    public static int[] twoSum2(int[] nums, int target) {

        HashMap<Integer, Integer> map = new HashMap<>();
        int[] t = new int[2];

        for (int i = 0; i < nums.length; i++) {

            int key = target - nums[i];

            if (map.containsKey(key)) {
                t[0]=map.get(key);
                t[1]=i;
                return t;
            }
            map.put(nums[i], i);
        }
        return null;
    }
}
