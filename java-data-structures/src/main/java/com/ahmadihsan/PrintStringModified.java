package com.ahmadihsan;

public class PrintStringModified {
    public static void main(String[] args) {
        print("hello world");
    }

    static void print(String str){
//        print original str
//        print total huruf vokal pada str
//        print str untuk konsolan uppercase dan vokal lowercase
        StringBuilder hasil = new StringBuilder();
        String kalimat = str;
        System.out.println("original str : " + kalimat);

        char[] vokal = {'a', 'i', 'u', 'e', 'o'};
        int countVokal = 0;

        for (int i = 0; i < str.length(); i++) {
            char huruf = str.charAt(i);

            switch (huruf) {
                case 'a', 'i', 'u', 'e', 'o',
                     'A', 'I', 'U', 'E', 'O' -> {
                    hasil.append(Character.toLowerCase(huruf));
                    countVokal++;
                }
                default -> hasil.append(Character.toUpperCase(huruf));
            }
        }


        System.out.println("vokal count : " + countVokal);
        System.out.println("modified : " + hasil);

    }
}
