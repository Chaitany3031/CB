package com.dailycodework.Lec25;

public class CheckPrime {
    public static void main(String[] args) {
       int k = 21;
        System.out.println(Prime(k));
    }
    public static int Prime(int k){
        //array of sieve
        int[]check = new int[k];
        check[0]=1;
        check[1]=1;
        for(int i=2;i*i<=check.length;i++){
            if(check[i]==0){
                for(int j=2;i*j<check.length;j++){
                    check[i*j]=1;
                }
            }
        }
        int c=0;
        for(int i=2;i<check.length;i++){
            if(check[i]==0){
                System.out.print(i+" ");
                c++;
            }
        }
        System.out.println();
        System.out.print("Count : ");
        return c;
    }
}
