package com.taitan.leetcode.double_point;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

/**
 * Copyright 2020-2030 邹德翔 All Rights Reserved.
 *
 * @Author dexiang.zou
 * @Date 2021/12/22 18:18
 * @Version 1.0.0
 *
 * Describe: 三数之和
 * 给你一个包含 n 个整数的数组 nums，判断 nums 中是否存在三个元素 a，b，c ，使得 a + b + c = 0 ？请你找出所有和为 0 且不重复的三元组。
 *
 * 注意：答案中不可以包含重复的三元组
 *
 * 示例 1：
 * 输入：nums = [-1,0,1,2,-1,-4]
 * 输出：[[-1,-1,2],[-1,0,1]]
 *
 * 示例 2：
 * 输入：nums = []
 * 输出：[]
 *
 * 示例 3：
 * 输入：nums = [0]
 * 输出：[]
 *  
 * 提示：
 *
 * 0 <= nums.length <= 3000
 * -105 <= nums[i] <= 105
 *
 * 来源：力扣（LeetCode）
 * 链接：https://leetcode-cn.com/problems/3sum
 * 著作权归领扣网络所有。商业转载请联系官方授权，非商业转载请注明出处。
 */
public class ThreeSumIsZero {

    public static void main(String[] args) {
//        int[] arr = {-1, 0, 1, 2, -1, 4};
        int[] arr = {3, 0, 3, 2, -4, 0, -3, 2, 2, 0, -1, -5};
//        int[] arr = {1, 1, -2};
//        int[] arr = {0};

        System.out.println(threeSum(arr));
    }

    /**
     * 思路 排序 + 双指针解法 -> 对撞指针
     * 去重用 HashSet
     * @param nums [-1, 0, 1, 2, -1, -4] -> [-4, -1, -1, 0, 1, 2, 2]
     *             [-2, -1, -1, 1, 1]
     * @return
     */
    public static List<List<Integer>> threeSum(int[] nums) {

        List<List<Integer>> list = new ArrayList<>();

        if (nums.length < 3) {
            return list;
        }

        Arrays.sort(nums);

        HashSet<String> set = new HashSet<>();

        for (int i = 0; i < nums.length - 2 && nums[i] <= 0; i++) {

            int left = i + 1;
            int right = nums.length - 1;

            /** [-1, -1, 0, 1, 2, 2] */
            while (left < right) {

                if (nums[left] + nums[right] < -nums[i]) {
                    left++;
                    continue;
                } else if (nums[left] + nums[right] > -nums[i]) {
                    right--;
                    continue;
                } else {

                    String key = nums[i] + "" + nums[left] + "" + nums[right];
                    if (!set.contains(key)) {
                        set.add(key);
                        List<Integer> tmpList = new ArrayList<>();
                        tmpList.add(nums[i]);
                        tmpList.add(nums[left]);
                        tmpList.add(nums[right]);
                        list.add(tmpList);
                    }
                    left++;
                }
            }
        }
        return list;
    }
}
