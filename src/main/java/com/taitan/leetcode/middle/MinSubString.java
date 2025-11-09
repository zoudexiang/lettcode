package com.taitan.leetcode.middle;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * Copyright 2020-2030 邹德翔 All Rights Reserved.
 *
 * @Author dexiang.zou
 * @Date 2021/12/7 22:41
 * @Version 1.0.0
 *
 * 无重复字符的最长子串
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
 * 输入: s = "pwwkcew"
 * 输出: 4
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

        System.out.println(lengthOfLongestSubstring("tmmzuxt"));
//        System.out.println(lengthOfLongestSubstring("pwwkcew"));
    }


    /**
     * 通过滑动窗口
     */
    public static int lengthOfLongestSubstring(String str) {

        int max = 0;

        int beginIndex = 0;

        HashMap<Character, Integer> map = new HashMap<>();

        char[] arr = str.toCharArray();

        for (int i = 0; i < arr.length; i++) {


            // 已存在的字符的下标，如果大于等于开始索引，则更新 beginIndex 值
            if (map.containsKey(arr[i]) && map.get(arr[i]) >= beginIndex) {
                beginIndex = map.get(arr[i]) + 1;
            }

            map.put(arr[i], i);
            max = Math.max(max, i - beginIndex + 1);
        }

        return max;
    }
}
