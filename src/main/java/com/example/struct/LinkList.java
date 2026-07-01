package com.example.struct;

public class LinkList {
    class LinkNode {
        int value;
        LinkNode next;
    }

    LinkNode head;
    int size;

    public void add(int val) {
        LinkNode node = new LinkNode();

        node.value = val;
        // head = node;
        if (head == null) {
            head = node;
        } else {
            LinkNode cur = head;
            while (cur.next != null) {
                cur = cur.next;
            }
            cur.next = node;
        }
        size++;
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
        System.out.println(str);
    }

    public int len() {
        System.out.println(size);
        return size;
    }

    public void rem(int index) {
        LinkNode cur = head;
        if (index == 0) {
            head = cur.next;
        } else {
            for (int i = 0; i < index - 1; i++) {
                cur = cur.next;
            }
            cur.next = cur.next.next;
        }
        size--;
    }

    public int get(int index) {
        LinkNode cur = head;
        for (int i = 0; i < index; i++) {
            cur = cur.next;
        }
        return cur.value;
    }

    public int set(int index, int value) {
        LinkNode cur = head;
        for (int i = 0; i < index; i++) {
            cur = cur.next;
        }
        cur.value = value;
        return cur.value;
    }
    // 双链表，循环链表

}
