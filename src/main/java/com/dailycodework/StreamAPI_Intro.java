package com.dailycodework;

import java.util.Arrays;
import java.util.List;

public class StreamAPI_Intro {
    public static void main(String[] args) {
        List<String> al=Arrays.asList("Apple","Angur","Banana");
        System.out.println(al);
        al.stream().filter(x->x.charAt(0)=='A').forEach(System.out::println);
    }
}
