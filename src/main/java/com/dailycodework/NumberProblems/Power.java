package com.dailycodework.NumberProblems;

public class Power {
    public static void main(String[] args) {
        int a = 3 , b = 4;
        System.out.println(pow(a,b));
    }
    public static int pow(int a,int b){
        if(b==0){
            return 1;
        }
        int p = pow(a,b-1);
        return p*a;
//        return pow(a,b-1)*a;
    }
}
