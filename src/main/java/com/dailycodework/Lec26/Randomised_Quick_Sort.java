package com.dailycodework.Lec26;

import com.dailycodework.NumberProblems.Array_isSorted;

import java.util.Arrays;
import java.util.Random;

public class Randomised_Quick_Sort {
    public static void main(String[] args) {
        int[] k = {5,1,2,3,8,7};
        Quick_Sort(k,0,k.length-1);
        System.out.println(Arrays.toString(k));
    }
    public static void Quick_Sort(int[]k,int c,int kc){
        if(c>=kc){
            return;
        }
        int idx = partition(k,c,kc);//O(n^2)
        Quick_Sort(k,c,idx-1);
        Quick_Sort(k,idx+1,kc);
    }
    public static int partition(int[]k, int c, int kc){
        Random rn = new Random();
        int ri = rn.nextInt(kc-c);
        int tt = k[ri];
        k[ri]=k[kc];
        k[kc]=tt;
        int item = k[kc];
        int idx = c;
        for(int i=c;i<kc;i++){
            if(k[i]<item){
                int temp = k[idx];
                k[idx]=k[i];
                k[i]=temp;
                idx++;
            }
        }
        int temp = k[idx];
        k[idx] = k[kc];
        k[kc]=temp;
        return idx;
    }
}
