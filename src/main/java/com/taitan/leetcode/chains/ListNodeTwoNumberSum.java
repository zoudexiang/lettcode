package com.taitan.leetcode.chains;

import com.taitan.leetcode.bean.ListNode;

/**
 * Copyright 2020-2030 邹德翔 All Rights Reserved.
 *
 * @Author dexiang.zou
 * @Date 2021/12/7 22:07
 * @Version 1.0.0
 *
 * Describe: 两数相加
 *
 * 给你两个 非空 的链表，表示两个非负的整数。它们每位数字都是按照 逆序 的方式存储的，并且每个节点只能存储 一位 数字。
 *
 * 请你将两个数相加，并以相同形式返回一个表示和的链表。
 *
 * 你可以假设除了数字 0 之外，这两个数都不会以 0 开头
 *
 * 示例 1：
 * 输入：l1 = [2,4,3], l2 = [5,6,4]
 * 输出：[7,0,8]
 * 解释：342 + 465 = 807.
 *
 * 示例 2：
 * 输入：l1 = [0], l2 = [0]
 * 输出：[0]
 *
 * 示例 3：
 * 输入：l1 = [9,9,9,9,9,9,9], l2 = [9,9,9,9]
 * 输出：[8,9,9,9,0,0,0,1]
 *  
 *
 * 提示：
 * 每个链表中的节点数在范围 [1, 100] 内
 * 0 <= Node.val <= 9
 * 题目数据保证列表表示的数字不含前导零
 */
public class ListNodeTwoNumberSum {

    public static void main(String[] args) {
        ListNode l1 = new ListNode(2);
        l1.next = new ListNode(4);
        l1.next.next = new ListNode(3);

        ListNode l2 = new ListNode(5);
        l2.next = new ListNode(6);
        l2.next.next = new ListNode(4);

        System.out.println(addTwoNumbers(l1, l2));
    }

    /**
     * 自己的
     * @param left 2 -> 4 -> 3
     * @param right 5 -> 6 -> 4
     * @return
     */
    public static ListNode addTwoNumbers(ListNode left, ListNode right) {

        ListNode res = new ListNode(0);

        ListNode tmp1 = left;
        ListNode tmp2 = right;

        // 进位
        int s = 0;

        while (tmp1.next == null || tmp2.next == null) {

            // 都不为空
            if (left.next != null && right.next != null) {
                int val = left.val + right.val + s;
                s = val / 10;
                int g = val % 10;
                res.val = g;
                left = left.next;
                right = right.next;
            }

            // 左链表为空
            if (left.next == null) {

            }

            // 右链表为空
            if (right.next == null) {

            }

        }
        return res;
    }


    /**
     * 网上的
     * @param l1 2 -> 4 -> 3
     * @param l2 5 -> 6 -> 4
     * @return
     */
    public static ListNode addTwoNumbers1(ListNode l1, ListNode l2) {

        ListNode root = new ListNode(0);
        ListNode cursor = root;

        int carry = 0;

        while(l1 != null || l2 != null || carry != 0) {
            int x = l1 != null ? l1.val : 0;
            int y = l2 != null ? l2.val : 0;
            int sumVal = x + y + carry;

            carry = sumVal / 10;

            ListNode sumNode = new ListNode(sumVal % 10);
            cursor.next = sumNode;
            cursor = sumNode;

            if(l1 != null) l1 = l1.next;
            if(l2 != null) l2 = l2.next;
        }

        return root.next;
    }
}



