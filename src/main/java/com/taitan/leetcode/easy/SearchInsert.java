package com.taitan.leetcode.easy;

/**
 * Copyright 2020-2030 邹德翔 All Rights Reserved.
 *
 * @Author dexiang.zou
 * @Date 2021/12/18 22:38
 * @Version 1.0.0
 *
 * Describe: 搜索插入位置 -> 折半查找
 *
 * 给定一个排序数组和一个目标值，在数组中找到目标值，并返回其索引。如果目标值不存在于数组中，返回它将会被按顺序插入的位置。
 *
 * 请必须使用时间复杂度为 O(log n) 的算法。
 *
 * 示例 1:
 * 输入: nums = [1,3,5,6], target = 5
 * 输出: 2
 *
 * 示例 2:
 * 输入: nums = [1,3,5,6], target = 2
 * 输出: 1
 *
 * 示例 3:
 * 输入: nums = [1,3,5,6], target = 7
 * 输出: 4
 *
 * 示例 4:
 * 输入: nums = [1,3,5,6], target = 0
 * 输出: 0
 *
 * 示例 5:
 * 输入: nums = [1], target = 0
 * 输出: 0
 *  
 * 提示:
 * 1 <= nums.length <= 104
 * -104 <= nums[i] <= 104
 * nums 为无重复元素的升序排列数组
 * -104 <= target <= 104
 *
 * 来源：力扣（LeetCode）
 * 链接：https://leetcode-cn.com/problems/search-insert-position
 * 著作权归领扣网络所有。商业转载请联系官方授权，非商业转载请注明出处。
 */
public class SearchInsert {

    public static void main(String[] args) {

        int[] arr = {1, 3, 5, 6};
        System.out.println(searchInsert(arr, 5));
    }

    /**
     * 折半查找 - 时间复杂度 log(n)
     * @param nums
     * @param target
     * @return
     */
    public static int searchInsert(int[] nums, int target) {

        return findValue(nums, 0, nums.length, target);
    }

    /**
     *
     * @param nums [1,3,5,6]
     * @param left
     * @param right
     * @param target
     * @return
     */
    public static int findValue(int[] nums, int left, int right, int target) {

        if (nums[left] > nums[right]) {
            return 0;
        }

        int middle = (left + right) / 2;

        if (nums[left] > nums[middle]) {
            // 像左递归查找
            findValue(nums, left, middle-1, target);
        } else if (nums[right] < nums[middle]) {
            // 像右递归查找
            findValue(nums, middle+1, right, target);
        } else {
            //
            return middle;
        }
        return 0;
    }


}
