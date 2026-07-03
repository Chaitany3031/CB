package com.dailycodework.Lec21;

public class Is_char_Present {
    public static void main(String[] args) {
        String k = "kxvx";
        char ck = 'c';
        int idx = 0;
        System.out.println(
                find(k,ck,idx));
    }
    public static boolean find(String k , char ck, int idx){
        for(int i=idx;i<k.length();i++){
            if(k.charAt(i)==ck){
                return true;
            }
        }
       return false;
    }
}
