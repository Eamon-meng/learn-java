package com.example.struct;

public class Main {
    public static void main(String[] args) {
        // ArrList list = new ArrList();
        // list.add();
        // list.rem();
        // list.get();
        // list.set();
        // list.len();
        // list.all();
        // 内置类型
        // 自定义类型
        LinkList list = new LinkList();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.all();
        list.len();
        int result = list.get(2);
        assert result == 3;

        list.rem(list.len() - 1);
        assert list.len() == 4;

        list.set(1, 9);
        int result2 = list.get(1);
        assert result2 == 9;
        list.all();
    }
}
