package com.ahmadihsan;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class FindNumbersByAddOperation {

    public static void main(String[] args) {
        int[] numbers = {1,3,5,4,2,6};
        int[] result  = findNumbers(numbers, 8);
        int[] resultSet  = findNumbersWithSet(numbers, 8);
        System.out.println(Arrays.toString(result));
        System.out.println(Arrays.toString(resultSet));
    }

    static int[] findNumbers(int[] arr, int target) {
        int[] result = new int[2];

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++) {
                if(arr[i] + arr[j] == target) {
                    result[0] = arr[i];
                    result[1] = arr[j];
                    return result;
                }
            }
        }

        return result;
    }

    static int[] findNumbersWithSet(int[] arr, int target) {
        Set<Integer> seen = new HashSet<>();

        for (int num : arr) {
            int complement = target - num; // angka yang kita butuhkan untuk pasangannya
            if (seen.contains(complement)) {
                return new int[]{complement, num}; // langsung return pasangan
            }
            seen.add(num);
        }

        return new int[0]; // kalau tidak ada pasangan yang cocok
    }
}
