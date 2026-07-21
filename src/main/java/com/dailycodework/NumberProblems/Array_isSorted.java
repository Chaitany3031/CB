package com.dailycodework.NumberProblems;

public class Array_isSorted {
    public static void main(String[] args) {
        int[]k = {1,2,3,4,1};
        System.out.println(isSorted(k,0));
    }
    public static boolean isSorted(int[]k,int i){
        if(i==k.length-1){
            return true;
        }
        if(k[i]>k[i+1]){
            return false;
        }
        return isSorted(k,i+1);
    }
}
