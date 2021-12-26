package com.taitan.leetcode.hard;

import com.sun.org.apache.bcel.internal.generic.IF_ACMPEQ;

/**
 * Copyright 2020-2030 邹德翔 All Rights Reserved.
 *
 * @Author dexiang.zou
 * @Date 2021/12/25 11:24
 * @Version 1.0.0
 *
 * Describe: 寻找两个正序数组的中位数
 *
 * 给定两个大小分别为 m 和 n 的正序（从小到大）数组 nums1 和 nums2。请你找出并返回这两个正序数组的 中位数 。
 *
 * 算法的时间复杂度应该为 O(log (m+n)) 。
 *
 * 示例 1：
 * 输入：nums1 = [1,3], nums2 = [2]
 * 输出：2.00000
 * 解释：合并数组 = [1,2,3] ，中位数 2
 *
 * 示例 2：
 * 输入：nums1 = [1,2], nums2 = [3,4]
 * 输出：2.50000
 * 解释：合并数组 = [1,2,3,4] ，中位数 (2 + 3) / 2 = 2.5
 *
 * 示例 3：
 * 输入：nums1 = [0,0], nums2 = [0,0]
 * 输出：0.00000
 *
 * 示例 4：
 * 输入：nums1 = [], nums2 = [1]
 * 输出：1.00000
 *
 * 示例 5：
 * 输入：nums1 = [2], nums2 = []
 * 输出：2.00000
 *
 * 提示：
 *
 * nums1.length == m
 * nums2.length == n
 * 0 <= m <= 1000
 * 0 <= n <= 1000
 * 1 <= m + n <= 2000
 * -106 <= nums1[i], nums2[i] <= 106
 */
public class FindMedianSortedArrays {

    public static void main(String[] args) {
        int[] nums1 = {0, 0};
        int[] nums2 = {0, 0};

        System.out.println(findMedianSortedArrays(nums1, nums2));
    }

    public static double findMedianSortedArrays(int[] nums1, int[] nums2) {

        int numLen1 = nums1.length;
        int numLen2 = nums2.length;

        int[] arr = new int[numLen1 + numLen2];

        double result = 0d;

        int num1Index = 0;
        int num2Index = 0;

        for (int i = 0; i < numLen1 + numLen2; i++) {

            if (num1Index >= numLen1) {
                arr[i] = nums2[num2Index];
                num2Index++;
                continue;
            }

            if (num2Index >= numLen2) {
                arr[i] = nums1[num1Index];
                num1Index++;
                continue;
            }

            if (nums1[num1Index] < nums2[num2Index]) {
                arr[i] = nums1[num1Index];
                num1Index ++;
            } else {
                arr[i] = nums2[num2Index];
                num2Index ++;
            }
        }

        if (arr.length % 2 == 0) {
            result = (arr[arr.length / 2] + arr[arr.length / 2 - 1]) * 1.0d / 2;
        } else {
            result = arr[arr.length / 2];
        }

        return result;
    }
}
