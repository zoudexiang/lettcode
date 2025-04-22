package com.taitan.leetcode.easy;

/**
 * Copyright 2020-2030 邹德翔 All Rights Reserved.
 *
 * @Author dexiang.zou
 * @Date 2021/12/11 19:18
 * @Version 1.0.0
 *
 * Describe: 回文数
 *
 * 给你一个整数 x ，如果 x 是一个回文整数，返回 true ；否则，返回 false 。
 *
 * 回文数是指正序（从左向右）和倒序（从右向左）读都是一样的整数。例如，121 是回文，而 123 不是。
 *
 *  
 * 示例 1：
 * 输入：x = 121
 * 输出：true
 *
 * 示例 2：
 * 输入：x = -121
 * 输出：false
 * 解释：从左向右读, 为 -121 。 从右向左读, 为 121- 。因此它不是一个回文数。
 *
 * 示例 3：
 * 输入：x = 10
 * 输出：false
 * 解释：从右向左读, 为 01 。因此它不是一个回文数。
 *
 * 示例 4：
 * 输入：x = -101
 * 输出：false
 *  
 *
 * 提示：-231 <= x <= 231 - 1
 *  
 * 进阶：你能不将整数转为字符串来解决这个问题吗？
 */
public class Palindrome {

    public static void main(String[] args) {

        System.out.println(isPalindrome1(1234554321));
    }

    // 思路：对撞指针
    public static boolean isPalindrome1(int x) {
        boolean isPalindrome = true;

        if (x < 10 && x >= 0) {
            return true;
        }

        if (x < 0) {
            return false;
        }

        char[] arr = String.valueOf(x).toCharArray();

        int leftPoint = 0;
        int rightPoint = arr.length - 1;

        for (int i = 0; i < arr.length / 2; i++) {
            if (arr[leftPoint] == arr[rightPoint]) {
                leftPoint++;
                rightPoint--;
                continue;
            } else {
                isPalindrome = false;
                break;
            }
        }

        return isPalindrome;
    }

    public static boolean isPalindrome(int x) {

        boolean flag = true;

        int a = 0;
        int b = x;

        StringBuilder builder = new StringBuilder();

        if (x < 0) {
            return false;
        }

        while (flag) {

            a = b % 10; // 3 -> 2 -> 1
            b = b / 10; // 12 -> 1 -> 0
            builder.append(a); // "321"
            if (b == 0) {
                flag = false;
            }
        }

        try {
            return Integer.parseInt(builder.toString()) == x ? true : false;
        } catch (Exception e) {
            return false;
        }
    }
}
