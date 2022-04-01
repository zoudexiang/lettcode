package com.taitan.leetcode.chains;

import com.taitan.leetcode.bean.ListNode;

/**
 * Copyright 2020-2030 邹德翔 All Rights Reserved.
 *
 * @Author dexiang.zou
 * @Date 2022/1/10 11:54
 * @Version 1.0.0
 * <p>
 * Describe: 链表反转
 */
public class ReverseChains {

    public static void main(String[] args) {


    }

    /**
     *
     * @param listNode 1 -> 2 -> 3
     * @return
     */
    public static ListNode reverse(ListNode listNode) {

        ListNode newHead = null;

        while (listNode != null) {

            ListNode remain = listNode.next;

            listNode.next = newHead;

            newHead = listNode;
            listNode = remain;
        }

        return newHead;
    }
}
