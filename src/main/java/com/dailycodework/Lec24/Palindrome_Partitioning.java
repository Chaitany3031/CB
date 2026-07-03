package com.dailycodework.Lec24;

import java.util.ArrayList;
import java.util.List;

public class Palindrome_Partitioning { //131 leetcode
    public static void main(String[] args) {
        List<String> ky = new ArrayList<>();
        String k = "aab";
        System.out.println(Partitioning(k,"",ky));;
    }
    public static  List<String> Partitioning(String k , String ck, List<String>ky){
        if(k.length()==0){
            ky.add(ck);
            return ky;
        }
        for (int i=1;i<=k.length();i++){ // run loop till length (<=)
            String kc = k.substring(0,i);
            if(Check_Palindrome(kc)){
                
            Partitioning(k.substring(i),ck+kc+" | ",ky);
            }
        }
        return ky;
    }
    public static boolean Check_Palindrome(String k){
        int i = 0;
        int j = k.length()-1;
        while(i<j){
            if(k.charAt(i)!=k.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}
