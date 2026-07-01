package com.example.linkList;

public class ListNode {
    // 链表组成部分 节点 数据和指向下一个节点的引用 直到null就结束了， 单链表，双链表，循环列表，
    // 链表的插入和删除比数组快，因为只需要改引用，不都要改其他元素
    int val;
    ListNode next;

    ListNode(int value) {
        val = value;
        next = null;
    }

}
