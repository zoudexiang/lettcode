package com.taitan.leetcode.easy;

/**
 * Copyright 2020-2030 邹德翔 All Rights Reserved.
 *
 * @Author dexiang.zou
 * @Date 2021/12/16 14:06
 * @Version 1.0.0
 *
 * Describe: 大数相加
 * 给定两个字符串形式的非负整数 num1 和 num2, 计算它们的和并同样以字符串形式返回。
 *
 * 你不能使用任何內建的用于处理大整数的库（比如 BigInteger）, 也不能直接将输入的字符串转换为整数形式。
 *
 * 示例 1：
 * 输入：num1 = "11", num2 = "123"
 * 输出："134"
 *
 * 示例 2：
 * 输入：num1 = "456", num2 = "77"
 * 输出："533"
 * 示例 3：
 *
 * 输入：num1 = "0", num2 = "0"
 * 输出："0"
 *  
 * 提示：
 *
 * 1 <= num1.length, num2.length <= 104
 * num1 和 num2 都只包含数字 0-9
 * num1 和 num2 都不包含任何前导零
 */
public class AddStrings {

    public static void main(String[] args) {

        System.out.println("456".substring(3, 4));

//        System.out.println(addStrings1("456", "77"));
    }


    public static String addStrings1(String num1, String num2) {

        String shortNum = "";
        String longNum = "";
        if (num1.length() >= num2.length()) {
            longNum = new StringBuffer(num1).reverse().toString();
            shortNum = new StringBuffer(num2).reverse().toString();
        } else {
            longNum = new StringBuffer(num2).reverse().toString();
            shortNum = new StringBuffer(num1).reverse().toString();
        }

        StringBuilder builder = new StringBuilder();

        int temp = 0;
        for (int i = 0; i < longNum.length(); i++) {

            String longChar = longNum.substring(i, i + 1);

            if (i >= shortNum.length() - 1) {
                // 都有位

                String shortChar = shortNum.substring(i, i + 1);

                builder.append(Integer.parseInt((longChar + shortChar + temp)) % 10 + "");

                temp = Integer.parseInt((longChar + shortChar + temp)) / 10;
            } else {
                // 只有长串有位
                builder.append(Integer.parseInt((longChar + temp)) % 10 + "");
                temp = Integer.parseInt((longChar + temp)) / 10;

                if (i == longNum.length() - 1) {
                    builder.append(temp + "");
                }
            }
        }


        return builder.reverse().toString();
    }

    /**
     * 时间复杂度 O(n)
     * @param num1
     * @param num2
     * @return
     */
    public static String addStrings(String num1, String num2) {

        StringBuilder builder = new StringBuilder();

        int l = num1.length();
        int r = num2.length();

        int abs = Math.abs(l - r);

        for (int i = 0; i < abs; i++) {
            builder.append("0");
        }

        if (l >= r) {
            num2 = builder.toString() + num2;
        } else {
            num1 = builder.toString() + num1;
        }

        char[] char_1 = num1.toCharArray();
        char[] char_2 = num2.toCharArray();

        int mid_sum = 0;
        int b = 0;

        StringBuilder result = new StringBuilder();

        for (int i = num1.toCharArray().length - 1; i >= 0 ; i--) {

            int sum = Integer.parseInt(char_1[i] + "") + Integer.parseInt(char_2[i] + "") + mid_sum;
            mid_sum = sum / 10;
            b = sum % 10;

            result.append(b + "");

            if ( i == 0 && mid_sum > 0) {
                result.append(mid_sum);
            }
        }
        return result.reverse().toString();
    }
}
