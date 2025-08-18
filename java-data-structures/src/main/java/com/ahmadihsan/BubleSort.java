package com.ahmadihsan;


import java.util.Arrays;

public class BubleSort {
    public static void main(String[] args) {
        int[] nums = {4,2,5,3,6};

        System.out.println("sebelum buble sort");
        for (int num : nums){
            System.out.print(num + " ");
        }
        boolean swapped;
        for (int i = 0, size = nums.length; i < size - 1; i++) {
            swapped = false;
            for (int j = 0; j < size - i - 1; j++) {
                if (nums[j] > nums[j + 1]) {
                    int temp = nums[j];
                    nums[j] = nums[j + 1];
                    nums[j + 1] = temp;
                    swapped = true;
                }
                printArr(nums);
            }
            if (!swapped) break; // array sudah terurut, keluar lebih awal
        }


        System.out.println("setelah buble sort");
        for (int num : nums){
            System.out.print(num + " ");
        }


    }

    static void printArr(int[] arr){
        System.out.println(Arrays.toString(arr));
    }
}
