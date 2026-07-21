package com.dailycodework.Lec26;

import java.util.Arrays;

public class Quick_Sort {
    public static void main(String[] args) {
        int[] arr = {5,7,2,1,8,3,4};
        Quick_Sort(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));
    }
    public static void Quick_Sort(int[]arr,int si, int ei ){
        if(si>=ei){return;}
        int idx = Partition(arr,si,ei);
        Quick_Sort(arr,si,idx-1);;
        Quick_Sort(arr,idx+1,ei);

    }
    public static int Partition(int[]arr, int si,int ei){
        // swap on basis of below
        int item = arr[ei];
        // swap with following below
        int idx = si;
        for(int i=si;i<ei;i++){
            if(arr[i]<item){
                int temp = arr[idx];
                arr[idx] = arr[i];
                arr[i]=temp;
                idx++;
            }
        }
        int temp = arr[idx];
        arr[idx] = arr[ei];
        arr[ei] = temp;
        return idx;
    }
}
