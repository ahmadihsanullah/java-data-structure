package com.ahmadihsan;

public class StringReverse {
    public static void main(String[] args) {
        print("ahmad ihsan");
    }

    static void print(String str) {
        StringBuilder result = new StringBuilder();
        for (int i = str.length() - 1; i >= 0; i--) {
            result.append(str.charAt(i));
        }
        System.out.println(result.toString());
    }
}
