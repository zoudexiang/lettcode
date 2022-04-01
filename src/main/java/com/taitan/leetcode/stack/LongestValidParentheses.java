package com.taitan.leetcode.stack;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

/**
 * Copyright 2020-2030 邹德翔 All Rights Reserved.
 *
 * @Author dexiang.zou
 * @Date 2022/1/19 11:38
 * @Version 1.0.0
 *
 * Describe: 最长有效括号
 *
 * 给你一个只包含 '(' 和 ')' 的字符串，找出最长有效（格式正确且连续）括号子串的长度
 *
 * 示例 1：
 * 输入：s = "(()"
 * 输出：2
 * 解释：最长有效括号子串是 "()"
 *
 * 示例 2：
 * 输入：s = ")()())"
 * 输出：4
 * 解释：最长有效括号子串是 "()()"
 *
 * 示例 3：
 * 输入：s = ""
 * 输出：0
 *
 * 示例 3：
 * 输入：s = "()(())"
 * 输出：0
 *
 * 提示：
 * 0 <= s.length <= 3 * 104
 * s[i] 为 '(' 或 ')'
 */
public class LongestValidParentheses {

    public static void main(String[] args) {

        System.out.println(longestValidParentheses("()(()))("));
    }

    /**
     * 保持栈底元素为当前已经遍历过的元素中「最后一个没有被匹配的右括号的下标」，这样的做法主要是考虑了边界条件的处理，栈里其他元素维护左括号的下标：
     *
     * 对于遇到的每个 ‘(’，我们将它的下标放入栈中
     * 对于遇到的每个 ‘)’ ，我们先弹出栈顶元素表示匹配了当前右括号：
     * 如果栈为空，说明当前的右括号为没有被匹配的右括号，我们将其下标放入栈中来更新我们之前提到的「最后一个没有被匹配的右括号的下标」
     * 如果栈不为空，当前右括号的下标减去栈顶元素即为「以该右括号为结尾的最长有效括号的长度」
     *
     * @param s   ()(())
     * @return
     */
    public static int longestValidParentheses(String s) {

        int max = 0;

        Stack<Integer> stack = new Stack<>();

        stack.push(-1);

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                stack.push(i);
            } else {
                stack.pop();
                if (stack.isEmpty()) {
                    stack.push(i);
                } else {
                    max = Math.max(max, i - stack.peek());
                }
            }
        }
        return max;
    }

    /**
     *
     * @param s )()())    ()(())
     * @return
     */
    public static int longestValidParenthesesTmp(String s) {


        List<Character> list = new ArrayList<>();

        char[] arr = s.toCharArray();

        int res = 0;

        for (int i = 0; i < arr.length; i++) {

            if (i < arr.length - 1) {
                if (arr[i] == '(' && arr[i+1] == ')') {
                    list.add('(');
                    list.add(')');

                    if (list.size() > res)
                        res = list.size();

                    i = i + 1;
                } else {
                    list.clear();
                }
            }
        }

        return res;
    }
}
