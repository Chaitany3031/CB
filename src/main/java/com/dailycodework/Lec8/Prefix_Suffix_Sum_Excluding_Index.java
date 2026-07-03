package com.dailycodework.Lec8;

public class Prefix_Suffix_Sum_Excluding_Index {
    public static void main(String[] args) {
        int[] k = {3,31,30,21};
        Prefix(k);
        Suffix(k);
    }
    public static void Prefix(int[]k){
        int[]left = new int[k.length];
        left[0]=k[0];
        for(int i=1;i<k.length;i++){
//            left[i]=left[i-1]+k[i];
            left[i]=Math.max(left[i-1],k[i]); //02:18:14
        }
        for(int kc=0;kc<k.length;kc++){
            System.out.print(left[kc]+" ");
        }
        System.out.println();
    }
    public static void Suffix(int[]k){
        int[]left = new int[k.length];
        left[k.length-1]=k[k.length-1];
        for(int i=k.length-2;i>=0;i--){
//            left[i]=left[i+1]+k[i];
            left[i]=Math.max(left[i+1],k[i]); //02:18:14
        }
        for(int kc=0;kc<k.length;kc++){
            System.out.print(left[kc]+" ");
        }
        System.out.println();
    }
}
