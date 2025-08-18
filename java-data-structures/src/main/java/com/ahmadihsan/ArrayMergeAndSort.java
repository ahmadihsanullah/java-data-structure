package com.ahmadihsan;

import java.util.Arrays;

public class ArrayMergeAndSort {

    public static void main(String[] args) {
        int[] arr1 = {4,2,5,2,6,3,9};
        int[] arr2 = {1,3,2,7,8,10};

        int[] arr = print(arr1, arr2);
        System.out.println(Arrays.toString(arr));

    }

    static int[] print(int[] arr1, int[] arr2) {

        int[] result = new int[arr1.length + arr2.length];

//       salin array 1
        for (int i = 0; i < arr1.length ;  i++) {
            result[i] = arr1[i];
        }

//        salin array 2
        for(int j = 0; j < arr2.length ; j++) {
            result[arr1.length + j] =  arr2[j];
        }

        Arrays.sort(result);

        return result;
    }
}
