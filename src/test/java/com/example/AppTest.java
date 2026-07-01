
package com.example;

import java.util.Arrays;
import java.util.Scanner;

/**
 * Hello world!
 */
public class AppTest {
    public static void main(String[] args) {
        int[] numbers = main2();
        int[] arr = sortArray(numbers);
        intArraytoString(arr);
    }

    // 1 11 33 65 71 任意输入没有次数限制 一行通过空格识别输入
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