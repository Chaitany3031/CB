package com.dailycodework.Lec15;

import java.util.Scanner;
//cbaeicde
public class GoodString {
    public static void main(String[] args) {
        Scanner ck = new Scanner(System.in);
        String k = ck.next();
        System.out.println(goodstring(k));
    }
    public static int goodstring(String k){
        int ans = 0 , c = 0;
        for(int i=0;i<k.length();i++){
            char ck = k.charAt(i);
            if(vowel(ck)){
                c++;
                ans=Math.max(ans,c);
            }else{
                c=0;
            }
        }
        return ans;
    }
    public static boolean vowel(char ck){
        if(ck=='a' || ck=='e' || ck=='i' || ck=='o' || ck=='u'){
            return true;
        }
        return false;
    }
}
