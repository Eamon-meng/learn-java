package com.example.linkList;

public class Main {
    public static void main(String[] args) {
        ListNode listNode = new ListNode(0); // 正常面向对象编程 内存分配存放堆和栈里
        ListNode listNode2 = new ListNode(10);
        ListNode listNode3 = new ListNode(20);
        ListNode listNode4 = new ListNode(30);

        listNode.next = listNode2; // 建立静态链接关系，形成链表结构
        listNode2.next = listNode3;
        listNode3.next = listNode4;
        // 上面的步骤都是静态指向，CPU没有动态执行这个时候缺少一个确定性的有限自动机,
        // 遍历自动机（动态执行）
        ListNode cur = listNode;
        while (cur != null) {
            System.out.println("cur.val" + cur.val);
            cur = cur.next;
        }
        // 编写插入节点，删除节点
    }
}
