package com.dailycodework.Lec19;

public class Coin_Toss {
    public static void main(String a[]){
        int k = 3;
        toss(k,"");
    }
    public static void toss(int k,String ck){
        if(k==0){
            System.out.println(ck);
            return;
        }
        toss(k-1,ck+"H");
        toss(k-1,ck+"T");
    }
}
