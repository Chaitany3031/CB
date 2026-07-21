package com.dailycodework.NumberProblems;

public class Print_Dec {
    public static void main(String[] args) {
        int n = 5;
        PD(5);
    }
    public static void PD(int n){
        if(n==0){
            return;
        }
//        PD(n-1);
        System.out.println(n);
        PD(n-1);
    }
}
