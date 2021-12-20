package com.taitan.leetcode.easy;

import java.util.Stack;

/**
 * Copyright 2020-2030 邹德翔 All Rights Reserved.
 *
 * @Author dexiang.zou
 * @Date 2021/12/20 11:51
 * @Version 1.0.0
 *
 * Describe: 加一
 *
 * 给定一个由 整数 组成的 非空 数组所表示的非负整数，在该数的基础上加一。
 *
 * 最高位数字存放在数组的首位， 数组中每个元素只存储单个数字。
 *
 * 你可以假设除了整数 0 之外，这个整数不会以零开头。
 *
 * 示例 1：
 * 输入：digits = [1,2,3]
 * 输出：[1,2,4]
 * 解释：输入数组表示数字 123。
 *
 * 示例 2：
 * 输入：digits = [4,3,2,1]
 * 输出：[4,3,2,2]
 * 解释：输入数组表示数字 4321。
 *
 * 示例 3：
 * 输入：digits = [0]
 * 输出：[1]
 *
 * 提示：
 *
 * 1 <= digits.length <= 100
 * 0 <= digits[i] <= 9
 *
 * 来源：力扣（LeetCode）
 * 链接：https://leetcode-cn.com/problems/plus-one
 * 著作权归领扣网络所有。商业转载请联系官方授权，非商业转载请注明出处。
 */
public class Add1 {

    public static void main(String[] args) {
        int[] arr = {0};
        System.out.println(plusOne(arr));
    }

    /**
     * 自己实现 时间复杂度 O(n)
     * @param digits
     * @return
     */
    public static int[] plusOne(int[] digits) {

        Stack<Integer> stack = new Stack<>();

        int middle = 0;
        int val = 0;

        for (int i = digits.length - 1; i >= 0; i--) {

            if (i == digits.length - 1) {
                val = digits[i] + 1;
            } else {
                val = digits[i] + middle;
            }

            middle = val / 10;

            stack.push(val % 10);

            if (i == 0 && middle != 0) {
                stack.push(middle);
            }
        }

        int size = stack.toArray().length;

        int[] res = new int[size];

        for (int i = 0; i < size; i++) {
            res[i] = stack.pop();
        }
        return res;
    }

    /**
     * 其他人的思路 时间复杂度 O(n)
     * @param digits
     * @return
     */
    public static int[] plusOne1(int[] digits) {

        for (int i = digits.length - 1; i >= 0; i--) {
            if (digits[i] != 9) {
                digits[i]++;
                return digits;
            }
            digits[i] = 0;
        }

        int[] res = new int[digits.length + 1];
        // 其他默认都是 0
        res[0] = 1;

        return res;
    }
}
