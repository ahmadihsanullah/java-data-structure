package com.ahmadihsan;

public class InsertionSort {
    public static void main(String[] args) {
       int[] arr = {3,5,4,1,7,6,8};
        System.out.println("sebelum insertion sort");
        for (int num : arr){
            System.out.print(num + " ");
        }

       for(int i = 1; i < arr.length ; i ++){
            int j = i - 1;
            int key = arr[i];
            while (j >= 0 && arr[j] > key) {
                arr[j+1] = arr[j];
                j--;
            }
//            j nya sudah ada di indeks -1
            arr[j+1] = key;
       }
        System.out.println();
        System.out.println("sesudah insertion sort");
        for (int num : arr){
            System.out.print(num + " ");
        }

    }
}
