package com.taitan.leetcode.recursion;

/**
 * Copyright 2020-2030 邹德翔 All Rights Reserved.
 *
 * @Author dexiang.zou
 * @Date 2022/1/18 17:22
 * @Version 1.0.0
 * 递归专题
 * Describe: 折半查找
 */
public class HalfFind {

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8};
        System.out.println(binarySearch(arr, 0, 7, 4));
    }

    /**
     *
     * @param arr {1, 2, 3, 4, 5, 6, 7}
     * @param left 左下标
     * @param right 右下标
     * @param target 目标值
     * @return
     */
    public static int binarySearch(int[] arr, int left, int right, int target) {

        int n = (left + right) / 2;
        if (arr[n] == target) {
            return n;
        }

        if (arr[n] > target) {
            return binarySearch(arr, n, right - 1, target);
        } else {
            return binarySearch(arr, n + 1, right, target);
        }
    }
}
