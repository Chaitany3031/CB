package com.dailycodework.Lec11;

public class Search_in_Rotated_Sorted_Array {
    public static void main(String[] args) {
        int[]k = {4,5,6,7,0,1,2};
        int target = 0;
        System.out.println(Search(k,target)); //02:18:15
    }
    public static int Search(int []k, int target){
        int lo = 0 , hi = k.length-1;
        while(lo<=hi){
            int mid = (hi-lo)/2+lo;
            if(k[mid]==target){
                return mid;
            }else if(k[mid]>=k[lo]){//mid is on upper line
                if(k[lo]<=target && k[mid]>target){
                    hi=mid-1;
                }else{
                    lo=mid+1;
                }
            }else{// mid is on lower line
                if(k[mid]<target && k[hi]>=target){
                    lo = mid + 1;
                }else{
                    hi = mid- 1;
                }
            }
        }
        return -1;
    }
}
