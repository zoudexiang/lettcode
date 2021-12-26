package com.taitan.leetcode.middle;

import java.util.HashSet;
import java.util.Set;

/**
 * Copyright 2020-2030 邹德翔 All Rights Reserved.
 *
 * @Author dexiang.zou
 * @Date 2021/12/25 8:38
 * @Version 1.0.0
 *
 * Describe: 给定一个字符串 s ，请你找出其中不含有重复字符的 最长子串 的长度
 *
 * 示例 1:
 * 输入: s = "abcabcbb"
 * 输出: 3
 * 解释: 因为无重复字符的最长子串是 "abc"，所以其长度为 3。
 *
 * 示例 2:
 * 输入: s = "bbbbb"
 * 输出: 1
 * 解释: 因为无重复字符的最长子串是 "b"，所以其长度为 1。
 *
 * 示例 3:
 * 输入: s = "pwwkew"
 * 输出: 3
 * 解释: 因为无重复字符的最长子串是 "wke"，所以其长度为 3。
 *      请注意，你的答案必须是 子串 的长度，"pwke" 是一个子序列，不是子串
 *
 * 示例 4:
 * 输入: s = ""
 * 输出: 0
 *  
 * 提示：
 *
 * 0 <= s.length <= 5 * 104
 * s 由英文字母、数字、符号和空格组成
 */
public class LengthOfLongestSubstring {

    public static void main(String[] args) {

        System.out.println(lengthOfLongestSubstring("abcbcdefghjk"));

        String str = "abc";
        System.out.println(str.charAt(0));
        System.out.println(str.charAt(1));
        System.out.println(str.charAt(2));
    }

    public static int lengthOfLongestSubstring(String s) {
        int max = 0;

        Set<Character> set = new HashSet<>();

        for (int i = 0; i < s.length(); i++) {

            for (int j = i; j < s.length(); j++) {

                if (set.contains(s.charAt(j))) {
                    max = Math.max(max, set.size());
                    break;
                }

                if(j == s.length() - 1 && !set.contains(s.charAt(j))) {
                    max = Math.max(max, set.size() + 1);
                }

                set.add(s.charAt(j));
            }
            set.clear();
        }

        return max;
    }

    public static int lengthOfLongestSubstring1(String s) {

        int max = 0;

        Set<Character> set = new HashSet<>();

        boolean flag = true;

        for (int i = 0; i < s.length(); i++) {

            for (int j = i; j < s.length() && flag; j++) {

                if (set.contains(s.charAt(j))) {
                    max = Math.max(max, set.size());
                    flag = false;
                }

                if(j == s.length() - 1 && !set.contains(s.charAt(j))) {
                    max = Math.max(max, set.size() + 1);
                }

                set.add(s.charAt(j));
            }
            flag = true;
            set.clear();
        }

        return max;
    }
}
