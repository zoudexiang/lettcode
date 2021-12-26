package com.taitan.leetcode.middle;

/**
 * Copyright 2020-2030 邹德翔 All Rights Reserved.
 *
 * @Author dexiang.zou
 * @Date 2021/12/25 14:51
 * @Version 1.0.0
 *
 * Describe:给你一个字符串 s，找到 s 中最长的回文子串。
 *
 * 示例 1：
 * 输入：s = "babad"
 * 输出："bab"
 * 解释："aba" 同样是符合题意的答案
 *
 * 示例 2：
 * 输入：s = "cbbd"
 * 输出："bb"
 *
 * 示例 3：
 * 输入：s = "a"
 * 输出："a"
 *
 * 示例 4：
 * 输入：s = "ac"
 * 输出："a"
 *  
 * 提示：
 *
 * 1 <= s.length <= 1000
 * s 仅由数字和英文字母（大写和/或小写）组成
 *
 * 来源：力扣（LeetCode）
 * 链接：https://leetcode-cn.com/problems/longest-palindromic-substring
 * 著作权归领扣网络所有。商业转载请联系官方授权，非商业转载请注明出处。
 */
public class LongestPalindrome {

    public static void main(String[] args) {

        String str = "babad";
        System.out.println(longestPalindrome(str));
    }

    public static String longestPalindrome(String s) {

        int size = s.length();

        int max = 0;
        String result = "";

        for (int i = 0; i < size; i++) {

            for (int j = size; j > 0; j--) {

                String str = s.substring(i, j);

                if (str.length() <= max) {
                    break;
                }

                int left = 0;
                int right = str.length() - 1;

                boolean flag = false;

                while (left <= right) {
                    if (str.charAt(left) != str.charAt(right)) {
                        break;
                    }

                    if (left + 1 == right || left == right) {
                        flag = true;
                        if (str.length() > max) {
                            result = str;
                        }
                    }

                    left++;
                    right--;
                }

                if (flag && result.length() >= max) {
                    max = result.length();
                    break;
                }
            }
        }

        return result;
    }
}
