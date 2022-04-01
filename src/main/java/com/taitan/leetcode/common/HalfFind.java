package com.taitan.leetcode.common;

/**
 * Copyright 2020-2030 邹德翔 All Rights Reserved.
 *
 * @Author dexiang.zou
 * @Date 2021/12/21 12:36
 * @Version 1.0.0
 *
 * Describe: 折半查找
 */
public class HalfFind {

    public static void main(String[] args) {

        int[] arr = {2,5,12,24,35,44,64,75,78,87,88,89,90};

        System.out.println(findValue(arr,0, arr.length,78));
    }

    /**
     *
     * @param arr
     * @param from
     * @param to
     * @param key
     * @return
     */
    public static int findValue(int[] arr, int from, int to, int key) {

        int middle = (from + to) / 2;
        int temp = arr[middle];

        if (temp > key) {
            to = middle - 1;
        } else if (temp < key) {
            from = middle + 1;
        } else if (temp == key){
            return middle;
        } else {
            return Integer.MIN_VALUE;
        }
        return findValue(arr, from, to, key);
    }
}
