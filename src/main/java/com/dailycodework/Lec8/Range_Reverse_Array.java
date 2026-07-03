package com.dailycodework.Lec8;

public class Range_Reverse_Array {
    public static void main(String[] args) {
        int[] k = {21,30,31};
        Rev(k,0,2);
        for(int kc=0;kc<k.length;kc++){
            System.out.print(k[kc]+" ");
        }
        System.out.println();
    }
    public static void Rev(int[]k,int i,int j){
        while(i<j){
            int temp = k[i];
            k[i] = k[j];
            k[j] = temp;
            i++;
            j--;
        }

    }
}
