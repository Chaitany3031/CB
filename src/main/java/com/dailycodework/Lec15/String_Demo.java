package com.dailycodework.Lec15;

public class String_Demo {
    public static void main(String[] args) {
        String s1 = "abc";
        String s2 = "abc";
        String s3 = new String("abc");
        String s4 = new String("abc");
        System.out.println(s1==s3);
        System.out.println(s1==s2);
        System.out.println(s1.equals(s3));
        int[] k = new int[21];
        System.out.println(k.length);//property , variable
        System.out.println(s1.length());
    }
}
