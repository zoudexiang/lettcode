package com.taitan.leetcode.common;

/**
 * 冒泡排序
 */
public class BubbleSort {


    public static void main(String[] args) {

        int[] arr = {4, 1, 3, 5, 7, 3};

        int length = arr.length;

        for (int i = 0; i < length - 1; i++) {

            for (int j = i; j < length - i - 1; j++) {


                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }


        for (int i = 0; i < arr.length; i++) {

            System.out.print(arr[i]);
        }

    }
}
