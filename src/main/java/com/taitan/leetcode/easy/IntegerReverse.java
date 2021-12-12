package com.taitan.leetcode.easy;

/**
 * Copyright 2020-2030 邹德翔 All Rights Reserved.
 *
 * @Author dexiang.zou
 * @Date 2021/12/11 18:32
 * @Version 1.0.0
 *
 * Describe: 整数反转
 *
 * 给你一个 32 位的有符号整数 x ，返回将 x 中的数字部分反转后的结果。
 *
 * 如果反转后整数超过 32 位的有符号整数的范围 [−231,  231 − 1] ，就返回 0。
 *
 * 假设环境不允许存储 64 位整数（有符号或无符号）
 *
 * 示例 1：
 * 输入：x = 123
 * 输出：321
 *
 * 示例 2：
 * 输入：x = -123
 * 输出：-321
 *
 * 示例 3：
 * 输入：x = 120
 * 输出：21
 *
 * 示例 4：
 * 输入：x = 0
 * 输出：0
 */
public class IntegerReverse {

    public static void main(String[] args) {
        System.out.println(reverse(-2099999999));
    }

    /**
     * 时间复杂度 O(n)
     * @param x
     * @return
     */
    public static int reverse(int x) {

        String str = String.valueOf(x);
        StringBuilder builder = new StringBuilder();

        String s = str;

        if (str.substring(0, 1).equals("-")) {
            // 负数
            builder.append('-');
            s = str.substring(1, str.length());
        }

        for (int i = s.length(); i >= 1; i--) {
            builder.append(s.substring(i-1, i));
        }

        try {
            int res = Integer.parseInt(builder.toString());
            return res;
        } catch (Exception e) {
            return 0;
        }
    }
}
