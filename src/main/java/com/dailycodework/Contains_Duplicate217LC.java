package com.dailycodework;

public class Contains_Duplicate217LC {
    public static void main(String[] args) {
        int[]k = {2,14,18,22,22};
        System.out.println(Found(k));
    }
    public static boolean Found(int[]nums){
        int i=0;
        int j=1;
        while(j<nums.length){
            if(nums[i]==nums[j]){
                return true;
            }
            i++;
            j++;
        }
        return false;
    }
}
