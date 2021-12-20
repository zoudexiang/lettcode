package com.taitan.leetcode.bean;

/**
 * Copyright 2020-2030 邹德翔 All Rights Reserved.
 *
 * @Author dexiang.zou
 * @Date 2021/12/20 10:45
 * @Version 1.0.0
 *
 * Describe: 链表实体类
 */
public class ListNode {

     public int val;
     public ListNode next;

     public ListNode() {
     }

    public ListNode(int val) {
         this.val = val;
     }

    public ListNode(int val, ListNode next) {
         this.val = val;
         this.next = next;
     }
}
