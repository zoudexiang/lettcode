package com.taitan.leetcode.easy;

/**
 * Copyright 2020-2030 邹德翔 All Rights Reserved.
 *
 * @Author dexiang.zou
 * @Date 2021/12/11 17:34
 * @Version 1.0.0
 *
 * Describe: 爬楼梯  动态规划
 *
 * 假设你正在爬楼梯。需要 n 阶你才能到达楼顶。
 *
 * 每次你可以爬 1 或 2 个台阶。你有多少种不同的方法可以爬到楼顶呢？
 *
 * 注意：给定 n 是一个正整数。
 *
 * 示例 1：
 * 输入： 2
 * 输出： 2
 * 解释： 有两种方法可以爬到楼顶。
 * 1.  1 阶 + 1 阶
 * 2.  2 阶
 *
 * 示例 2：
 * 输入： 3
 * 输出： 3
 * 解释： 有三种方法可以爬到楼顶。
 * 1.  1 阶 + 1 阶 + 1 阶
 * 2.  1 阶 + 2 阶
 * 3.  2 阶 + 1 阶
 *
 * 思路：当 n >= 3 后, 就是菲波那切数列
 */
public class ClimbStairs {

    public static void main(String[] args) {

        int n = 4;

        int[] arr = new int[n];

        System.out.println(climbStairs(arr, n));
    }

    /**
     * 时间复杂度 O(n)
     * @param arr
     * @param n
     * @return 菲波那切数列 1 2 3 5 8 13
     */
    private static int climbStairs(int[] arr, int n) {
        if (n == 1) {
            return 1;
        }

        if (n == 2) {
            return 2;
        }

        arr[0] = 1;
        arr[1] = 2;

        for (int i = 3; i <= n; i++) {
            arr[i-1] = arr[i-2] + arr[i-3];
        }
        return arr[n-1];
    }
}
