package com.dailycodework.LC;

//import java.lang.reflect.Array;
import java.util.Arrays;

public class Partition_Array_into_Disjoint_Intervals_915 {
    public static void main(String[] args) {
        int[] nums = {5,0,3,8,6};
        Suffix_Min(nums);
        System.out.println();
        Prefix_Max(nums);
        System.out.println();
        System.out.println(partition(nums));
    }
    public static void Prefix_Max(int[]nums){
        int n = nums.length;
        int[]prefix_max = new int[n];
        prefix_max[0]=nums[0];
        for(int i=1;i<n;i++){
            //whenever we want to take min or max we need library funtion
            prefix_max[i]=Math.max(prefix_max[i-1],nums[i]);

        }
        System.out.print("Prefix Max : "+ Arrays.toString(prefix_max));
    }
    public static void Suffix_Min(int[]nums){
        int n = nums.length;
        int[]suffix_min = new int[n];
        suffix_min[n-1]=nums[n-1];
        for(int i=n-2;i>=0;i--){
            //whenever we want to take min or max we need library funtion
            suffix_min[i]=Math.min(suffix_min[i+1],nums[i]);

        }
        System.out.print("Suffix Min : "+ Arrays.toString(suffix_min));
//        for(int i=0;i<n;i++){
//            System.out.print(suffix_min[i]+" ");
//        }
//        System.out.println();
    }
    public static int partition(int[] nums){
        //prefix
        int n = nums.length;
        int[]prefix_max = new int[n];
        prefix_max[0]=nums[0];
        for(int i=1;i<n;i++){
            //whenever we want to take min or max we need library funtion
            prefix_max[i]=Math.max(prefix_max[i-1],nums[i]);

        }
        //suffix
        int[]suffix_min = new int[n];
        suffix_min[n-1]=nums[n-1];
        for(int i=n-2;i>=0;i--){
            //whenever we want to take min or max we need library funtion
            suffix_min[i]=Math.min(suffix_min[i+1],nums[i]);

        }
        for(int i=0;i<n-1;i++){
            if(prefix_max[i]<=suffix_min[i+1]){
                return i+1;
            }
        }
        return -1;
    }
}
