package com.dailycodework.Lec26;

import java.util.Random;

public class Random_Number {
    public static void main(String[] args) {
        int l = 10 , h = 100;
        Random rn = new Random();
        for(int i=0;i<10;i++){
            int k = rn.nextInt(h-l+1)+l;
            System.out.println(k);
        }
    }
}
