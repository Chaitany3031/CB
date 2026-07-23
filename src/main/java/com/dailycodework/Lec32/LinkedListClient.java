package com.dailycodework.Lec32;

public class LinkedListClient {
    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        ll.addFirst(21);
        ll.addFirst(31);
        ll.addFirst(30);
        ll.addLast(2130);
//        ll.addAtIndex(21,6);
//        ll.getAtIndex(1);
        ll.removeAtIndex(3);
        ll.display();
    }
}
