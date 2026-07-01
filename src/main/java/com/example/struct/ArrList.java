package com.example.struct;

/**
 * Hello world!
 */

// 面向对象编程 类，构造方法，实例对象，实例方法， 静态方法，
// Java 面向对象编程 核心理念：封装-多态-继承-抽象

// 访问权限 private ────→ 默认 ────→ protected ────→ public
// ---------只在本类 本包可访问 子类可访问 任何人可访问

// 类和对象的关系

// 栈内存 和 堆内存 内存图的概念

// 堆和栈那个占内存？

// 深拷贝和浅拷贝包括递归继承等等在内存中的一个分布和理解

// 内存栈 和数据结构栈

// 栈和队列 栈：先进后出，队列：先进先出 这个是数据结构逻辑访问

// 堆内存和栈内存是物理存储位置

public class ArrList {
    int[] totalArray = new int[0];

    public void add(int value) {
        int[] newArrys = new int[totalArray.length + 1];
        for (int i = 0; i < totalArray.length; i++) {
            newArrys[i] = totalArray[i];
        }

        newArrys[totalArray.length] = value;
        totalArray = newArrys;
    }

    public void all() {
        if (totalArray.length > 0) {
            System.out.println(arrayToString(totalArray));
        } else {
            System.out.println("totalArray数组为空");
        }
    }

    public int get(int index) {
        if (index < 0 || index >= totalArray.length) {
            throw new Error();
        }
        return totalArray[index];
    }

    public void rem(int index) {

        int[] newArrys = new int[totalArray.length - 1];
        int newIndex = 0;
        for (int i = 0; i < totalArray.length; i++) {
            if (index == i) {
                continue;
            }
            newArrys[newIndex] = totalArray[i];
            newIndex++;
        }
        totalArray = newArrys;
    }

    public int len() {
        return totalArray.length;
    }

    public void set(int index, int value) {
        totalArray[index] = value;
    }

    private String arrayToString(int[] totalArray) {
        String str = "";
        for (int i = 0; i < totalArray.length; i++) {
            if (i < totalArray.length - 1) {
                str = str + totalArray[i] + ",";
            } else {
                str = str + totalArray[i];
            }
        }
        return str;
    }

}