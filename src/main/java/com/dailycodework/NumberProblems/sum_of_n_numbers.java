package com.dailycodework.NumberProblems;

public class sum_of_n_numbers {
    public static void main(String[] args) {
        int n = 5;
        System.out.println(sum(n));
    }
    public static int sum(int n){
        if(n==0){
            return 0;
        }
        int s = sum(n-1); //TC : O(n)
        return n+s;
//        return n+sum(n-1);
    }
}
