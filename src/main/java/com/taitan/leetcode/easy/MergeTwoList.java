package com.taitan.leetcode.easy;

import com.taitan.leetcode.bean.ListNode;

/**
 * Copyright 2020-2030 邹德翔 All Rights Reserved.
 *
 * @Author dexiang.zou
 * @Date 2021/12/20 10:44
 * @Version 1.0.0
 *
 * Describe: 合并有序链表
 *
 * 将两个升序链表合并为一个新的 升序 链表并返回。新链表是通过拼接给定的两个链表的所有节点组成的
 *
 * 示例 1
 * list1 [1 -> 2 -> 4]
 * list2 [1 -> 3 -> 4]
 *
 * merge [1 -> 1 -> 2 -> 3 -> 4 -> 4]
 *
 * 示例 2
 * list1 []
 * list2 []
 *
 * merge []
 *
 * 示例3
 * list1 []
 * list2 [0]
 *
 * merge [0]
 */
public class MergeTwoList {

    public static void main(String[] args) {

    }

    /**
     * 递归算法
     * @param list1 链表 1 -> [1, 2, 4]
     * @param list2 链表 2 -> [1, 3, 4]
     * @return
     */
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {

        ListNode res = new ListNode();

        if (list1 == null) return list2;
        if (list2 == null) return list1;

        res = list1.val < list2.val ? list1 : list2;

        res.next = mergeTwoLists(res.next, list1.val >= list2.val ? list1 : list2);

        return res;
    }
}
