package com.dailycodework.Lec21;

public class LetterCombinationsofaPhoneNumber {
    //static string keypad
    static String[]key={"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};

    public static void main(String[] args) {
        //combinations possible on below keys
        String k = "23";
        //recurrsive call
        print(k,"");
    }
    public static void print(String k , String ck){
        //base case hit 0 blank
        if(k.length()==0){
            //print ck and return
            System.out.println(ck);
            return;
        }
        char kc = k.charAt(0);// get 0 char from string
        String kxvx = key[kc-'0']; // string present on that key
        for(int i=0;i<kxvx.length();i++){ // loop on string of that key
            //get first character     |    add existing with string at key
            print(k.substring(1),ck+kxvx.charAt(i));
        }
    }

}
