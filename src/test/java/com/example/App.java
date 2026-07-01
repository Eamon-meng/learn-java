package com.example;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] strs = scanner.nextLine().split(" ");

        int[] nums = new int[strs.length];
        for (int i = 0; i < nums.length; i++) {
            nums[i] = Integer.parseInt(strs[i]);
        }
        System.out.println("=====输出=====>>>>>" + Arrays.toString(nums));
        // arr
        String[] arr = scanner.nextLine().split(" ");
        int[] str = new int[arr.length];
        for (int i = 0; i < str.length; i++) {
            str[i] = Integer.parseInt(arr[i]);
        }
        int[] mergedNums = IntStream.concat(Arrays.stream(nums),
                Arrays.stream(str)).toArray();
        System.out.println(Arrays.toString(mergedNums));
        // ===================================
        System.out.println("请输入命令：sum,avg,min,max,sort,输入 exit 退出");
        while (true) {
            String input = scanner.nextLine().trim();
            switch (input.toLowerCase()) {
                case "exit":
                    System.out.println("退出程序");
                    scanner.close();
                    return;
                case "sum":
                    sum(mergedNums); // sum
                    System.out.println("=====之和====>>>>>" + sum(mergedNums));
                    break;
                case "avg":
                    avg(mergedNums); // avg
                    System.out.println("=====平均值====>>>>>" + avg(mergedNums));
                    break;
                case "min":
                    min(mergedNums); // min
                    System.out.println("=====最小值====>>>>>>:" + min(mergedNums));
                    break;
                case "max":
                    max(mergedNums); // max
                    System.out.println("=====最大值====>>>>>>>>：" + max(mergedNums));
                    break;
                case "sort":
                    sort(mergedNums); // sort
                    System.out.println("=====排序后====>>>>>>" + Arrays.toString(sort(mergedNums)));
                    break;
                default:
                    System.err.println("未知命令，请重新输入！！！");
                    break;
            }

            // scanner.close();
        }
    }

    public static int sum(int[] nums) {
        int sums = 0;
        for (int i = 0; i < nums.length; i++) {
            sums += nums[i];
        }
        return sums;
    }

    public static double avg(int[] nums) {
        int sumAvg = 0;
        for (int i = 0; i < nums.length; i++) {
            sumAvg += nums[i];
        }
        double avg = (double) sumAvg / nums.length;
        return avg;
    }

    public static int min(int[] nums) {
        int min = nums[0];
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] < min) {
                min = nums[i];
            }
        }
        return min;
    }

    public static int max(int[] nums) {
        int max = nums[0];
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > max) {
                max = nums[i];
            }
        }
        return max;
    }

    public static int[] sort(int[] nums) {
        for (int i = 0; i < nums.length - 1; i++) {
            for (int j = 0; j < nums.length - 1 - i; j++) {
                if (nums[j] > nums[j + 1]) {
                    int temp = nums[j];
                    nums[j] = nums[j + 1];
                    nums[j + 1] = temp;
                }
            }
        }
        return nums;
    }

    public static int[] main2() {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = new int[10];
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = scanner.nextInt();
        }
        scanner.close();
        return numbers;
    }

    public static int[] sortArray(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    arr[j] = arr[j] + arr[j + 1];
                    arr[j + 1] = arr[j] - arr[j + 1];
                    arr[j] = arr[j] - arr[j + 1];
                }
            }
        }
        return arr;
    }

    public static void intArraytoString(int[] arr) {
        System.out.println("arrarrarr" + Arrays.toString(arr));
        Scanner scanner = new Scanner(System.in);
        String array = "";
        for (int i = 0; i < arr.length; i++) {
            if (i < arr.length - 1) {
                array = array + arr[i] + ",";
            } else {
                array = array + arr[i];
            }
        }
        System.out.println("===============>>>>>>>" + array);
        scanner.close();
    }
}