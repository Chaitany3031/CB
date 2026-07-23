package com.dailycodework.Lec11;

import java.util.Arrays;

public class DNF {
    public static void main(String[] args) {
        int[] k = {2,2,2,0,1,1};
        dnf(k);
    }
    public static void dnf(int []k){
        //start and end point
        int i=-0,zero=0,two=k.length-1;
        //traverse array
        while(i<=two){
            //solve if 2
            if(k[i]==2){
            int temp = k[i];
            k[i] = k[two];
            k[two]=temp;
            two--;
            }
            //solve if 0
            else if(k[i]==0){
                int temp = k[i];
                k[i] = k[zero];
                k[zero] = temp;
                zero++;
                i++;
            }
            //solve if 1
            else{
                i++;
            }
        }
        System.out.println(Arrays.toString(k));
    }
}
