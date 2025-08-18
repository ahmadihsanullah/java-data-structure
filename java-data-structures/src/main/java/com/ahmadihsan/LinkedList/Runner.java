package com.ahmadihsan.LinkedList;

public class Runner {
    public static void main(String[] args) {
        LinkedList list = new LinkedList();

        list.insert(18);
        list.insert(45);
        list.insertAt(1, 12);
        list.insertAtStart(25);

        list.insert( 55);

//        list.deleteAt(2);

        list.show();
    }
}
