package com.taitan.leetcode.easy;

import java.util.ArrayList;
import java.util.List;

/**
 * Copyright 2020-2030 邹德翔 All Rights Reserved.
 *
 * @Author dexiang.zou
 * @Date 2021/12/12 22:45
 * @Version 1.0.0
 *
 * Describe: 汇总区间
 *
 * 给定一个无重复元素的有序整数数组 nums
 *
 * 返回 恰好覆盖数组中所有数字 的 最小有序 区间范围列表。也就是说，nums 的每个元素都恰好被某个区间范围所覆盖，并且不存在属于某个范围但不属于 nums 的数字 x
 *
 * 列表中的每个区间范围 [a,b] 应该按如下格式输出：
 *
 * "a->b" ，如果 a != b
 * "a" ，如果 a == b
 *  
 * 示例 1：
 * 输入：nums = [0,1,2,4,5,7]
 * 输出：["0->2","4->5","7"]
 * 解释：区间范围是：
 * [0,2] --> "0->2"
 * [4,5] --> "4->5"
 * [7,7] --> "7"
 *
 * 示例 2：
 * 输入：nums = [0,2,3,4,6,8,9]
 * 输出：["0","2->4","6","8->9"]
 * 解释：区间范围是：
 * [0,0] --> "0"
 * [2,4] --> "2->4"
 * [6,6] --> "6"
 * [8,9] --> "8->9"
 *
 * 示例 3：
 * 输入：nums = []
 * 输出：[]
 *
 * 示例 4：
 * 输入：nums = [-1]
 * 输出：["-1"]
 *
 * 示例 5：
 * 输入：nums = [0]
 * 输出：["0"]
 *  
 *
 * 提示：
 *
 * 0 <= nums.length <= 20
 * -231 <= nums[i] <= 231 - 1
 * nums 中的所有值都 互不相同
 * nums 按升序排列
 */
public class SummaryRanges {

    public static void main(String[] args) {

        int[] arr = {0, 2, 3, 4, 6, 8, 9};
//        int[] arr = {};
        System.out.println(summaryRanges(arr));
    }

    public static List<String> summaryRanges(int[] nums) {

        List<String> list = new ArrayList<>();

        if (nums.length == 0) {
            return list;
        }

        if (nums.length == 1) {
            list.add(nums[0] + "");
            return list;
        }

        int start = nums[0];

        for (int i = 1; i < nums.length; i++) {

            if (!(nums[i] - nums[i-1] == 1)) {

                if (nums[i-1] == start) {
                    list.add(start + "");
                } else {
                    list.add(start + "->" + nums[i-1]);
                }

                start = nums[i];

                if (i == nums.length - 1) {
                    list.add(start + "");
                    return list;
                }
            }

            if (i == nums.length - 1) {
                list.add(start + "->" + nums[i]);
            }
        }
        return list;
    }
}
