package com.taitan.leetcode.recursion;

/**
 * Copyright 2020-2030 邹德翔 All Rights Reserved.
 *
 * @Author dexiang.zou
 * @Date 2022/1/18 16:32
 * @Version 1.0.0
 *
 * 递归算法专题
 * Describe: 阶乘
 */
public class Factorial {

    public static void main(String[] args) {

        System.out.println(factorial(3));
    }

    /**
     *
     * @param num
     * @return
     */
    public static long factorial(int num) {

        if (num == 1) {
            return 1;
        }
        return num * factorial(num - 1);
    }
}
