package com.example;

import java.util.Scanner;

/**
 * Hello world!
 */
public class ArrList {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] totalArray = new int[0];

        while (true) {
            System.out.println("请输入----");
            String[] input = scanner.nextLine().trim().split(" ");
            String command = input[0];
            if (command.equals("exit")) {
                System.out.println("退出程序");
                break;
            }

            // add rem get list 主命令 + 参数
            if (command.equals("add")) {
                totalArray = add(totalArray, input);
                System.out.println(arrayToString(totalArray));
                continue;
            }

            if (command.equals("get")) {
                int index = get(input);
                System.out.println(totalArray[index]);
                continue;
            }

            if (command.equals("set")) {
                set(input, totalArray);
                continue;
            }

            if (command.equals("len")) {
                int length = len(totalArray);
                System.out.println(length);
                continue;
            }

            if (command.equals("all")) {
                all(totalArray);
                continue;
            }

            if (command.equals("rem")) {
                totalArray = rem(totalArray, input);
                System.out.println(arrayToString(totalArray));
                continue;
            }
        }
        scanner.close();
    }

    public static int len(int[] totalArray) {
        return totalArray.length;
    }

    public static void set(String[] input, int[] totalArray) {
        String str = input[input.length - 1];
        String index = input[input.length - 2];
        int newIndex = Integer.parseInt(index);
        int newStr = Integer.parseInt(str);
        totalArray[newIndex] = newStr;
    }

    public static int[] add(int[] totalArray, String[] input) {
        if (input.length <= 1) {
            throw new Error();
        }

        int[] newArrys = new int[totalArray.length + input.length - 1];

        for (int i = 0; i < totalArray.length; i++) {
            newArrys[i] = totalArray[i];
        }

        for (int i = 1; i < input.length; i++) {
            int arg = Integer.parseInt(input[i]);
            newArrys[totalArray.length + i - 1] = arg;
        }
        totalArray = newArrys;
        return totalArray;
    }

    public static int get(String[] input) {
        if (input.length <= 1) {
            throw new Error();
        }
        String arg = input[input.length - 1];
        int index = Integer.parseInt(arg);
        return index;
    }

    public static int[] rem(int[] totalArray, String[] input) {
        if (input.length <= 1) {
            throw new Error();
        }
        String arg = input[input.length - 1];
        int index = Integer.parseInt(arg);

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
        return totalArray;
    }

    public static int[] all(int[] totalArray) {
        if (totalArray.length > 0) {
            System.out.println(arrayToString(totalArray));
        } else {
            System.out.println("totalArray数组为空");
        }
        return totalArray;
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