
package com.example;

import java.util.Scanner;

/**
 * Hello world!
 */
public class App3 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] totalArray = new int[0];

        while (true) {
            System.out.println("请输入----");
            String input = scanner.nextLine().trim();

            if (input.equals("exit")) {
                System.out.println("退出程序");
                break;
            }

            if (input.equals("sum")) {
                if (totalArray.length == 0) {
                    System.out.println("数组为空，无法计算总和");
                    continue;
                }
                System.out.println("之和=====》》》" + sum(totalArray));
                continue;
            }

            if (input.equals("avg")) {
                if (totalArray.length == 0) {
                    System.out.println("数组为空，无法计算平均值");
                    continue;
                }
                System.out.println("平均值=====》》》" + avg(totalArray));
                continue;
            }

            if (input.equals("min")) {
                if (totalArray.length == 0) {
                    System.out.println("数组为空，无法计算最小值");
                    continue;
                }
                System.out.println("最小值=====》》》" + min(totalArray));
                continue;
            }

            if (input.equals("max")) {
                if (totalArray.length == 0) {
                    System.out.println("数组为空，无法计算最大值");
                    continue;
                }
                System.out.println("最大值=====》》》" + max(totalArray));
                continue;
            }

            if (input.equals("sort")) {
                if (totalArray.length == 0) {
                    System.out.println("数组为空，无法排序");
                    continue;
                }
                sort(totalArray);

                System.out.println("排序=====》》》" + arrayToString(totalArray));
                continue;
            }

            if (input.equals("head")) {
                if (totalArray.length > 0) {
                    System.out.println(totalArray[0]);
                }
                continue;
            }

            if (input.equals("foot")) {
                if (totalArray.length > 0) {
                    System.out.println(totalArray[totalArray.length - 1]);
                }
                continue;
            }

            if (input.equals("rem")) {
                // 输入命令后
                System.out.println("请输入数组中取消的index：");
                if (totalArray.length > 0) {
                    String remIndexStr = scanner.nextLine().trim();
                    int remIndex = Integer.parseInt(remIndexStr);

                    int[] newArray = new int[totalArray.length - 1];
                    int index = 0;
                    for (int i = 0; i < totalArray.length; i++) {
                        if (remIndex == i) {
                            continue;
                        }
                        newArray[index] = totalArray[i];
                        index++;
                    }
                    totalArray = newArray;
                    System.out.println("删除后的数组：" + arrayToString(totalArray));
                } else {
                    System.out.println("数组为空，无法删除");
                }
                continue;

                // 输入的数字循环数组里的index，
                // 输入的数字=数组里的index的时候，数组里的index清除掉， 所以是删除索引的值
                // 然后重新循环数组给一个新数组输出一个新数组
            }

            try {
                String[] strs = input.split("\\s+");

                int[] nums = new int[strs.length];
                for (int i = 0; i < nums.length; i++) {
                    nums[i] = Integer.parseInt(strs[i]);
                }
                // totalArray = IntStream.concat(Arrays.stream(totalArray),
                // Arrays.stream(nums)).toArray();
                // 两个数组合并使用原生方法合并数组

                int[] newArrys = new int[totalArray.length + nums.length];
                for (int i = 0; i < totalArray.length; i++) {
                    newArrys[i] = totalArray[i];
                }
                for (int i = 0; i < nums.length; i++) {
                    newArrys[totalArray.length + i] = nums[i];
                }
                totalArray = newArrys;

                System.out.println("合并新的数组===》》》" + arrayToString(totalArray));
            } catch (Exception e) {
                System.err.println("未知命令，请重新输入！！！");
            }
        }

        // 合并任意行的数组
        // 执行计算函数
        // 声明变量合并数组
        scanner.close();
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

    public static String arrayToString(int[] totalArray) {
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