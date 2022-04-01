package com.taitan.leetcode.stack;

import java.util.HashMap;
import java.util.Stack;

/**
 * Copyright 2020-2030 邹德翔 All Rights Reserved.
 *
 * @Author dexiang.zou
 * @Date 2021/12/17 10:27
 * @Version 1.0.0
 *
 * Describe: 有效的符号
 * 给定一个只包括 '('，')'，'{'，'}'，'['，']' 的字符串 s ，判断字符串是否有效。
 *
 * 有效字符串需满足：
 *
 * 左括号必须用相同类型的右括号闭合。
 * 左括号必须以正确的顺序闭合。
 *
 * 示例 1：
 * 输入：s = "()"
 * 输出：true
 *
 * 示例 2：
 * 输入：s = "()[]{}"
 * 输出：true
 *
 * 示例 3：
 * 输入：s = "(]"
 * 输出：false
 *
 * 示例 4：
 * 输入：s = "([)]"
 * 输出：false
 *
 * 示例 5：
 * 输入：s = "{[]}"
 * 输出：true
 *  
 * 提示：
 *
 * 1 <= s.length <= 10^4
 * s 仅由括号 '()[]{}' 组成
 */
public class IsValid {

    public static void main(String[] args) {

        String str = "{[()()]}";

        System.out.println(isValid(str));
    }

    /**
     * 使用栈 -> 秒啊
     * @param s {[()()]}
     * @return
     */
    public static boolean isValid(String s) {
        // }])
        Stack<Character> stack = new Stack<>();

        for(char c: s.toCharArray()) {
            if(c == '(')
                stack.push(')');
            else if(c == '[')
                stack.push(']');
            else if(c =='{')
                stack.push('}');
            else if(stack.isEmpty() || c != stack.pop())
                return false;
        }
        return stack.isEmpty();
    }

    /**
     * 写几百行代码, 不如思路好
     * @param s
     * @return
     */
    public static boolean isValid1(String s) {

        String str = s;
        for (int i = 0; i < s.length() / 2; i++) {
            str = str.replace("{}", "").replace("[]", "").replace("()", "");
        }
        return str.length() == 0;
    }
}
