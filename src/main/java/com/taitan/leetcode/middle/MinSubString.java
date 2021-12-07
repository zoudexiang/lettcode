package com.taitan.leetcode.middle;

import java.util.HashSet;

/**
 * Copyright 2020-2030 邹德翔 All Rights Reserved.
 *
 * @Author dexiang.zou
 * @Date 2021/12/7 22:41
 * @Version 1.0.0
 *
 * Describe: 给定一个字符串 s ，请你找出其中不含有重复字符的 最长子串 的长度
 *
 * 示例 1:
 * 输入: s = "abcabcbb"
 * 输出: 3
 * 解释: 因为无重复字符的最长子串是 "abc"，所以其长度为 3
 *
 * 示例 2:
 * 输入: s = "bbbbb"
 * 输出: 1
 * 解释: 因为无重复字符的最长子串是 "b"，所以其长度为 1
 *
 * 示例 3:
 * 输入: s = "pwwkew"
 * 输出: 3
 * 解释: 因为无重复字符的最长子串是 "wke"，所以其长度为 3
 * 请注意，你的答案必须是 子串 的长度，"pwke" 是一个子序列，不是子串
 *
 * 示例 4:
 * 输入: s = ""
 * 输出: 0
 *  
 *
 * 提示：
 * 0 <= s.length <= 5 * 104
 * s 由英文字母、数字、符号和空格组成
 */
public class MinSubString {

    public static void main(String[] args) {

        System.out.println(lengthOfLongestSubstring("pww"));
    }

    /**
     *
     * @param str pwwkew
     * @return
     *
     * 以这个字符串为例：abcabcbb，当 i 等于 3 时，也就是指向了第二个 a, 此时我就需要查之前有没有出现过 a,
     * 如果出现了是在哪一个位置出现的。然后通过 last[index] 查到等于 1, 也就是说，如果 start 依然//不//等于 0 的话，
     * 那么当前窗口就有两个 a 了，也就是字符串重复了，所以我们需要移动当前窗口的 start 指针，
     * 移动到什么地方呢？移动到什么地方，窗口内就没有重复元素了呢？
     * 对了，就是 a 上一次出现的位置的下一个位置，就是 1 + 1 = 2。当 start == 2,
     * 当前窗口就没有了重复元素，那么以当前字符为结尾的最长无重复子串就是 bca,然后再和之前的 res 取最大值。然后 i 指向后面的位置，按照同样思路计算
     */
    public static int lengthOfLongestSubstring(String str) {

        int[] last = new int[128];

        for (int i = 0; i < 128; i++) {
            last[i] = -1;
        }

        int len = str.length();

        int res = 0;
        int start = 0; // 窗口开始位置

        for (int i = 0; i < len; i++) {

            int index = str.charAt(i); // p -> assic -> num -> 112 -> 119 -> 119 ->
            start = Math.max(start, last[index]); // Math.max(0, -1) -> 0 -> 0 -> 2
            res   = Math.max(res, i - start + 1); // Math.max(0, 1) -> 1 -> 2 -> 2
            last[index] = i + 1; // last[112] = 1 last[119]=2 last[119]=3
        }


        return res;
    }
}
