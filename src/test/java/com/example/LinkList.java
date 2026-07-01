package com.example;

public class LinkList {
    LinkNode head;
    int length = 0;

    public void add(int value) {
        LinkNode node = new LinkNode();
        node.value = value;
        if (head == null) {
            head = node;
        } else {
            LinkNode cur = head;
            while (cur.next != null) {
                cur = cur.next;
            }
            cur.next = node;
        }
        length++;
    }

    public void all() {
        LinkNode cur = head;
        String str = "";
        while (cur != null) {
            str += String.valueOf(cur.value);
            if (cur.next != null) {
                str += ",";
            }
            cur = cur.next;
        }
        System.out.println("链表：" + str);

    }

    public int get(int index) {
        LinkNode cur = head;
        for (int i = 0; i < index; i++) {
            cur = cur.next;
        }
        System.out.println("get：" + cur.value);
        return cur.value;
    }

    public void rem(int index) {
        LinkNode cur = head;
        if (index == 0) {
            head = head.next;
        } else {
            for (int i = 0; i < index - 1; i++) {
                cur = cur.next;
            }
            cur.next = cur.next.next;
        }
        length--;
    }

    public int len() {
        System.out.println("length:" + length);
        return length;
    }

    public void set(int index, int value) {
        LinkNode cur = head;
        for (int i = 0; i < index; i++) {
            cur = cur.next;
        }
        cur.value = value;
        System.out.println("set：" + String.valueOf(cur.value));
    }

}
