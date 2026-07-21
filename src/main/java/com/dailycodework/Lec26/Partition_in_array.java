package com.dailycodework.Lec26;

import javax.swing.text.Position;
import java.util.Arrays;

public class Partition_in_array { //doubt
    public static void main(String[] args) {
        int[]k ={5,7,2,1,8,3,4};
        Partition(k,0,1);
    }
    public static void Partition(int[]k,int si,int ei){
        //last element store in variable
        int item = k[ei];
        //start index
        int idx=si;
        for(int i=si;i<ei;i++){
            if(k[i]<item){
                int temp = k[idx];
                k[idx]=k[i];
                k[i]=temp;
                //increment idx++
                idx++;
            }
        }
        int temp = k[idx];
        k[idx]=k[ei];
        k[ei]=temp;
        System.out.println(Arrays.toString(k));
        System.out.println("Position of 4 is: "+idx);
    }
}
