package com.ahmadihsan;

import java.util.HashMap;

public class NumberCountFrequency {
    public static void main(String[] args) {
        int[] arr = {1,2,3,1,1,5,9,8,7,4,3,2,5,6,7,9,8};
        HashMap<Integer, String> map = histogramGenerator(arr);

        System.out.println(map);
    }

    static HashMap<Integer, String> histogramGenerator(int[] arr) {
        HashMap<Integer, String> map = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {
            if(!map.containsKey(arr[i])){
                map.put(arr[i], "*");
            }else{
                // Kalau sudah ada → ambil value lama lalu tambah "*"
                String oldValue = map.get(arr[i]);
                map.put(arr[i], oldValue + "*");
            }
        }
        return map;
    }
}
