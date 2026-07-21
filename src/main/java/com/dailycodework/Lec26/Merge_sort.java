package com.dailycodework.Lec26;

import java.util.Arrays;

public class Merge_sort {
    public static void main(String[] args) {
        int[] k = {7,5,2,4,3};
        int[]kxvx = Sorted(k,0,k.length-1);
        System.out.println(Arrays.toString(kxvx));
    }
    public static int[] Sorted(int k[],int si,int ei){
        //base case
        if(si==ei){
            int[]ans = new int[1];
            ans[0]=k[si];
            return ans;
        }
        int mid = (si+ei)/2;
        int a[] = Sorted(k,si,mid);
        int b[] = Sorted(k,mid+1,ei);
        return Merge_Two_Sorted_Array(a,b);
    }
    public static int[]Merge_Two_Sorted_Array(int[]a,int[]b){
        int n = a.length;
        int m = b.length;
        int[]ck = new int[n+m];
        int i=0,k=0,j=0;
        while(i<n && j<m){
            if(a[i]<b[j]){
                ck[k++]=a[i++];
            }else{
                ck[k++]=b[j++];
            }
        }
        while(i<n){
                ck[k++]=a[i++];

        }
        while(j<m){
                ck[k++]=b[j++];
        }
        return ck;
    }
}
