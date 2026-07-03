package com.dailycodework.Lec15;

public class PalindromeSolve {
    public static void main(String[] args) {
        String k = "naan";
        System.out.println(PalindromeChecker(k));
    }
    public static boolean PalindromeChecker(String k){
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
