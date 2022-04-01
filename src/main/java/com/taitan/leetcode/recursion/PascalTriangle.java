package com.taitan.leetcode.recursion;

/**
 * Copyright 2020-2030 邹德翔 All Rights Reserved.
 *
 * @Author dexiang.zou
 * @Date 2022/1/18 17:02
 * @Version 1.0.0
 * 递归专题
 * Describe: 杨辉三角
 *
 * 杨辉三角形又称 Pascal 三角形，它的第 i+1 行是 (a+b)i 的展开式的系数。
 * 它的一个重要性质是：三角形中的每个数字等于它两肩上的数字相加。
 *
 * 例如，下面给出了杨辉三角形的前 4 行：
 *      1
 *     1 1
 *    1 2 1
 *   1 3 3 1
 *  1 4 6 4 1
 * 1 5 10 10 5 1
 * 递归获取杨辉三角指定行、列(从0开始)的值
 * 注意：与是否创建杨辉三角无关
 */
public class PascalTriangle {

    public static void main(String[] args) {

        System.out.println(getValue(6, 3));
    }

    /**
     *
     * @param x 指定行
     * @param y 指定列
     * @return
     */
    public static long getValue(int x, int y) {

        if (x == 1 || x == 2 || y == 1 || y == x) {
            return 1;
        }
        return getValue(x - 1, y - 1) + getValue(x - 1, y);
    }
}
