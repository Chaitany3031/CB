package com.dailycodework.Lec26;

public class Pow_Log_N {
    public static void main(String[] args) {
        int a = 3, n = 9;
        System.out.println(pow(a,n));
    }
    public static int pow(int a, int n){
        if(n==0){
            return 1;
        }
        int ans = pow(a,n/2);
        ans=ans*ans;
        if(n%2!=0){
            ans=ans*ans*a;
        }
        return ans;
    }
}
