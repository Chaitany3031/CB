package com.dailycodework.Lec10;

import java.util.Arrays;

public class Insertion_Sort {
    public static void main(String[] args) {
        int[]k = {1,2,4,8,9,11,7};
        int n = k.length;
        int i = n-1;
        int item = k[i];
        int j = i-1;
        while(k[j]>item){
            k[j+1]=k[j];
            k[j]=item;
            j--;
        }
        System.out.println(Arrays.toString(k));//01:29:00
    }
}
