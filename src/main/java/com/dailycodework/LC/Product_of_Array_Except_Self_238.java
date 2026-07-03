package com.dailycodework.LC;

import java.util.Arrays;

public class Product_of_Array_Except_Self_238 {
    public static void main(String[] args) {
        int[] k = {2,3,4,5};
        int[] ck = Product_of_Array(k);
        for (int i = 0; i < ck.length; i++) {
            System.out.print(ck[i] + " ");
        }
        System.out.println();
    }
    public static int[] Product_of_Array(int[]k){
        int n = k.length;
        //prefix product
        int[] prefix = new int[n];
        prefix[0]=1;
        for(int i=1;i<n;i++){
            prefix[i]=prefix[i-1]*k[i-1];
        }
        //suffix product
        int[] suffix = new int[n];
        suffix[n-1]=1;
        for(int i=n-2;i>=0;i--){
            suffix[i]=suffix[i+1]*k[i+1];
        }
        //calculation
        int[] ans = new int[n];
        for(int i=0;i<n;i++){
            ans[i]=prefix[i]*suffix[i];
        }
        return ans;
    }
}
