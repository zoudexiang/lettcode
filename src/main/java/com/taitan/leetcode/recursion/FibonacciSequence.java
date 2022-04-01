package com.taitan.leetcode.recursion;

/**
 * Copyright 2020-2030 邹德翔 All Rights Reserved.
 *
 * @Author dexiang.zou
 * @Date 2022/1/18 16:39
 * @Version 1.0.0
 * 递归专题
 * Describe: 菲波那切数列
 */
public class FibonacciSequence {

    public static void main(String[] args) {

        System.out.println(fibonacci(5));
    }

    /**
     * 经典递归求解
     *
     * 1,1,2,3,5,8,13,21,34,...
     *
     * 那么，计算 fib(5) 时，需要计算 1 次 fib(4), 2 次 fib(3), 3 次 fib(2)，调用了 2 次 fib(1) * ，即：
     *
     * fib(5) = fib(4) + fib(3)
     *
     * fib(4) = fib(3) + fib(2) ；fib(3) = fib(2) + fib(1)
     *
     * fib(3) = fib(2) + fib(1)
     *
     * 这里面包含了许多重复计算，而实际上我们只需计算 fib(4)、fib(3)、fib(2) 和 fib(1) 各一次即可，
     * 后面的 optimizeFibonacci 函数进行了优化，使时间复杂度降到了 O(n).
     * @param n
     * @return
     */
    public static long fibonacci(int n) {

        if (n == 1 || n == 2) {
            return 1;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    /**
     * 优化经典递归
     * 1,1,2,3,5,8,13,21,34,...
     *
     * 那么，我们可以这样看：fib(1,1,5) = fib(1,2,4) = fib(2,3,3) = 5
     *
     * 也就是说，以1,1开头的斐波那契数列的第五项正是以1,2开头的斐波那契数列的第四项
     *
     * 而以1,2开头的斐波那契数列的第四项也正是以 2, 3 开头的斐波那契数列的第三项
     *
     * 更直接地，我们就可以一步到位：fib(2,3,3) = 2 + 3 = 5,计算结束
     *
     * 注意，前两个参数是数列的开头两项，第三个参数是我们想求的以前两个参数开头的数列的第几项
     * @param first
     * @param second
     * @param n
     * @return
     */
    public static long optimizeFibonacci(int first, int second, int n) {

        if (n > 0) {
            if (n == 1) {
                return first;
            }
            if (n == 2) {
                return second;
            }
            if (n == 3) {
                return first + second;
            }
            return optimizeFibonacci(second, first + second, n - 1);
        }
        return -1;
    }
}
