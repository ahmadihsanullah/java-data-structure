package com.ahmadihsan;

public class SelectionSort {
    public static void main(String[] args) {
        int[] arr = {4,2,6,8,7,3};
        System.out.println("sebelum selection sort");
        for (int value : arr){
            System.out.print(value + ", ");
        }
        System.out.println("");
        for (int i = 0; i < arr.length - 1 ; i++) {
            int minIndex = i;
            for (int j = i + 1 ; j < arr.length ; j++) {
                if(arr[minIndex] > arr[j]) {
                    minIndex = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }

        System.out.println("sesudah selection sort");
        for (int value : arr){
            System.out.print(value + ", ");
        }

    }
}
