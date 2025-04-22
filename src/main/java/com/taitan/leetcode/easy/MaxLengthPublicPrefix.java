package com.taitan.leetcode.easy;

/**
 * Copyright 2020-2030 邹德翔 All Rights Reserved.
 *
 * @Author dexiang.zou
 * @Date 2021/12/12 21:39
 * @Version 1.0.0
 *
 * Describe: 最长公共前缀
 *
 * 编写一个函数来查找字符串数组中的最长公共前缀
 *
 * 如果不存在公共前缀，返回空字符串 ""
 *
 * 示例 1：
 * 输入：strs = ["flower","flow","flight"]
 * 输出："fl"
 *
 * 示例 2：
 * 输入：strs = ["dog","racecar","car"]
 * 输出：""
 * 解释：输入不存在公共前缀。
 *  
 * 提示：
 * 1 <= strs.length <= 200
 * 0 <= strs[i].length <= 200
 * strs[i] 仅由小写英文字母组成
 */
public class MaxLengthPublicPrefix {

    public static void main(String[] args) {

//        String[] arr = {"c","acc","ccc"};
        String[] arr = {"flower","flow","flight"};
//        String[] arr = {"a"};
        System.out.println(longestCommonPrefix1(arr));
    }

    // 思路：贪心算法
    public static String longestCommonPrefix1(String[] strs) {

        String res = "";

        if (strs.length == 0) {
            return res;
        }

        if (strs.length == 1) {
            return strs[0];
        }

        String prefix = strs[0];

        for (int i = 1; i < strs.length; i++) {
            if (!strs[i].startsWith(prefix)) {
                prefix = prefix.substring(0, prefix.length() - 1);
                i = 0;
                continue;
            }
            if (i == strs.length - 1) {
                res = prefix;
                break;
            }
        }

        return res;
    }

    /**
     * 时间复杂度 O(n^2)
     * @param arr
     * @return
     */
    public static String longestCommonPrefix(String[] arr) {

        if (arr.length == 0) return "";

        String first = arr[0];

        String str = "";

        for (int i = first.length(); i > 0; i--) {

            str = first.substring(0, i);

            for (int j = 0; j < arr.length; j++) {

                if (arr[j].length() < str.length()) {
                    break;
                }

                if (arr[j].substring(0, i).equals(str)) {
                    if (j == arr.length - 1) {
                        return str;
                    }
                } else {
                    break;
                }
            }
        }
        return "";
    }
}
