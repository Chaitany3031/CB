package com.dailycodework.Lec11;

public class Kth_Root {
    public static void main(String[] args) {
        int n = 149;
        int k = 3;
        System.out.println(root(n,k));
        System.out.println("k");
    }
    public static int root(int n , int k){
        int lo = 1, ans = 0 , hi = n;
        int mid = (lo+hi)/2;
        while(lo<=hi){
            if(Math.pow(mid,k)<=n){
                ans = mid ;
                lo=mid+1;
            }else{
                hi=mid-1;
            }
        }
        return ans;
    }
}
