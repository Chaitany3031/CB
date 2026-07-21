package com.dailycodework.Lec26;

public class Count_Vowel {
    public static void main(String[] args) {
        String k = "coding";
        System.out.println(count(k));
    }
    public static int count(String k){
        if(k.length()==0){return 0;}
        char ch = k.charAt(0);
        if(ch=='a'|| ch=='e' || ch=='i' || ch=='o' || ch=='u'){
            return 1 + count(k.substring(1));
        }else{
            return count(k.substring(1));
        }
    }
}
