package com.example;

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

public class ArrListNew {
    // 储存数据数组
    private int[] totalArray;// 成员变量

    // 构造方法
    public ArrListNew() {
        this.totalArray = new int[0];
    }

    // 添加整个数组
    public void add(int[] input) {
        int[] newArrys = new int[totalArray.length + input.length];
        for (int i = 0; i < totalArray.length; i++) {
            newArrys[i] = totalArray[i];
        }

        for (int i = 0; i < input.length; i++) {
            newArrys[totalArray.length + i] = input[i];
        }
        this.totalArray = newArrys;
    }

    // 添加单个元素
    public void add(int value) {
        int[] newArrys = new int[totalArray.length + 1];
        for (int i = 0; i < totalArray.length; i++) {
            newArrys[i] = totalArray[i];
        }
        newArrys[totalArray.length] = value;
        this.totalArray = newArrys;

    }

    // 获取指定索引的元素
    public int get(int index) {
        if (index < 0 || index >= totalArray.length) {
            throw new Error();
        }
        return this.totalArray[index];
    }

    // 获取数组长度
    public int len() {
        return this.totalArray.length;
    }

    // 删除指定索引的元素
    public void rem(int index) {
        if (index < 0 || index >= totalArray.length) {
            throw new Error();
        }

        int[] newArrys = new int[totalArray.length - 1];
        int newIndex = 0;
        for (int i = 0; i < totalArray.length; i++) {
            if (index == i) {
                continue;
            }
            newArrys[newIndex] = totalArray[i];
            newIndex++;
        }
        this.totalArray = newArrys;
    }

    // 修改指定索引的值
    public void set(int index, int value) {
        if (index < 0 || index >= totalArray.length) {
            throw new Error();
        }
        this.totalArray[index] = value;
    }

    // 显示所有元素
    public void all() {
        if (totalArray.length > 0) {
            System.out.println(arrayToString(totalArray));
        } else {
            System.out.println("totalArray数组为空");
        }
    }

    public static int sum(int[] nums) {
        int sum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
        }
        return sum;
    }

    public static double avg(int[] nums) {
        int avg = 0;
        for (int i = 0; i < nums.length; i++) {
            avg += nums[i];
        }
        double sumAvg = (double) avg / nums.length;
        return sumAvg;
    }

    public static int min(int[] nums) {
        int min = nums[0];
        for (int i = 0; i < nums.length; i++) {
            if (min > nums[i]) {
                min = nums[i];
            }
        }
        return min;
    }

    public static int max(int[] nums) {
        int max = nums[0];
        for (int i = 0; i < nums.length; i++) {
            if (max < nums[i]) {
                max = nums[i];
            }
        }
        return max;
    }

    public static void sort(int[] nums) {
        for (int i = 0; i < nums.length - 1; i++) {
            for (int j = 0; j < nums.length - 1 - i; j++) {
                if (nums[j] > nums[j + 1]) {
                    // [nums[j],nums[j+1]] = [nums[j+1],nums[j]]
                    int temp = nums[j];
                    nums[j] = nums[j + 1];
                    nums[j + 1] = temp;
                }
            }
        }
    }

    // 工具方法
    public String arrayToString(int[] totalArray) {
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