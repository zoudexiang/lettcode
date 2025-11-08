package com.taitan.leetcode.easy;


/**
 * 字符串相加
 * 给定两个字符串形式的非负整数 num1 和num2 ，计算它们的和并同样以字符串形式返回。
 *
 * 你不能使用任何內建的用于处理大整数的库（比如 BigInteger）， 也不能直接将输入的字符串转换为整数形式。
 *
 *
 *
 * 示例 1：
 *
 * 输入：num1 = "11", num2 = "123"
 * 输出："134"
 * 示例 2：
 *
 * 输入：num1 = "456", num2 = "77"
 * 输出："533"
 * 示例 3：
 *
 * 输入：num1 = "0", num2 = "0"
 * 输出："0"
 */
public class Q415 {

    public static void main(String[] args) {
        System.out.println(addStrings("1", "9"));
    }

    public static String addStrings(String num1, String num2) {

        char[] arr1 = num1.toCharArray();
        char[] arr2 = num2.toCharArray();

        char[] longArr = arr1.length > arr2.length ? arr1 : arr2;
        char[] shortArr = arr1.length > arr2.length ? arr2 : arr1;

        StringBuilder builder = new StringBuilder();

        int t = 0;

        for (int i = longArr.length - 1; i >= 0; i--) {

            int shortArrIndex = i - (longArr.length - shortArr.length);

            int shortStr = shortArrIndex >= 0 ? Integer.parseInt(shortArr[shortArrIndex] + "") : 0;

            int sum = Integer.parseInt(longArr[i] + "") + shortStr + t;
            t = sum / 10;
            builder.append(sum % 10);
            // 最后判断长串遍历到 index = 0 时，需要判断 t 是否还有非 0 值，没有需要填充
            if (i == 0 && t > 0) {
                builder.append(t);
            }
        }

        return builder.reverse().toString();
    }
}
