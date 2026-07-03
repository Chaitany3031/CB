package com.dailycodework.Lec10;

import java.util.Arrays;

public class Bubble_Sort {
    public static void main(String[] args) {
        int[]k = {4,5,3,2,1};
        Sort(k);
    }
    public static void Sort(int[]k){
        int n = k.length;
        for(int turn=1;turn<k.length;turn++){
            for(int i=0;i<n-turn;i++){
                if(k[i]>k[i+1]){
                    int temp = k[i];
                    k[i] = k[i+1];
                    k[i+1] = temp;
                }
            }
        }
        System.out.println(Arrays.toString(k));
    }
}
