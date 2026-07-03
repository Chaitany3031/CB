package com.dailycodework.Lec21;

public class Permutations {
    //main
    public static void main(String[] args) {
        String k = "kxvx";
        print(k,"");
    }
    public static void print(String k,String ans ){
        //base case
        if(k.length()==0){
            System.out.println(ans);
            return;
        }
        for(int i=0;i<k.length();i++){
            char ch = k.charAt(i);
           if(Is_Char_Present(k,ch,i+1)==false){
               String s1 = k.substring(0,i);
               String s2 = k.substring(i+1);
               print(s1+s2,ans+ch);
           }
        }
    }
    public static boolean Is_Char_Present(String k, char ck, int idx){
        for(int i=idx;i<k.length();i++){
            if(k.charAt(i)==ck){
                return true;
            }
        }
        return false;
    }
}
