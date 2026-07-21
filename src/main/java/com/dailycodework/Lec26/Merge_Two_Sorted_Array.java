package com.dailycodework.Lec26;

import java.util.Arrays;

public class Merge_Two_Sorted_Array {
    public static void main(String a[]){
        int[] a1 = {0,1,2,3};
        int[] a2 = {2,5,6};
        Merger_Two_Array(a1,a2);
    }
    public static void Merger_Two_Array(int []a1, int []a2){
        int n=a1.length;
        int m=a2.length;
        int[] ans = new int[n+m];
        int i=0,j=0,k=0;
        while(i<n && j<m){
            if(a1[i]<a2[j]){
                ans[k++]=a1[i++];
            }
            else{
                ans[k++]=a2[j++];
            }
        }
        while(j<m){
                ans[k++]=a2[j++];
        }
        while(i<n){
                ans[k++]=a1[i++];
        }
        System.out.println(Arrays.toString(ans));
    }
}
