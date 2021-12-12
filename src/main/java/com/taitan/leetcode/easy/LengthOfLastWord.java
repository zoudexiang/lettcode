package com.taitan.leetcode.easy;

/**
 * Copyright 2020-2030 邹德翔 All Rights Reserved.
 *
 * @Author dexiang.zou
 * @Date 2021/12/12 22:37
 * @Version 1.0.0
 *
 * Describe: 最后一个单词的长度
 *
 * 示例 1：
 * 输入：s = "Hello World"
 * 输出：5
 *
 * 示例 2：
 * 输入：s = "   fly me   to   the moon  "
 * 输出：4
 *
 * 示例 3：
 * 输入：s = "luffy is still joyboy"
 * 输出：6
 *
 * 提示：
 *
 * 1 <= s.length <= 104
 * s 仅有英文字母和空格 ' ' 组成
 * s 中至少存在一个单词
 */
public class LengthOfLastWord {

    public static void main(String[] args) {
        String s = "luffy is still joyboy";
        System.out.println(lengthOfLastWord(s));
    }

    /**
     * 时间复杂度 O(1)
     * @param s
     * @return
     */
    public static int lengthOfLastWord(String s) {

        s = s.trim();

        String[] arr = s.split(" ");

        return arr[arr.length - 1].length();
    }
}
