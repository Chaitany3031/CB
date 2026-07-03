package com.dailycodework.Lec10;

import java.util.Arrays;

public class Selection_Sort {
    public static void main(String[] args) {
        int[] k = {4,-1,5,3,2,1,7,0};
        Sort(k);
    }
    public static void Sort(int[]k){
        for(int i=0;i<k.length;i++){
            int min = min_from_ith_index(k,i);
            int temp = k[i];
            k[i]=k[min];
            k[min]=temp;
        }
        System.out.println(Arrays.toString(k));
    }
    public static int min_from_ith_index(int[]k,int idx){
        int min = idx;
        for(int i=idx+1;i<k.length;i++){
            if(k[i]<k[min]){
                min=i;
            }
        }
        return min;
    }
}
