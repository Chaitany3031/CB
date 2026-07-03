package com.dailycodework.Lec25;

public class Palindromic_SubStrings {
    public static void main(String[] args) {
        String k = "naan";
        System.out.println(Axis_Orbit(k));
    }
    public static int Axis_Orbit(String k){
        //odd
        int odd=0;
        for(int axis=0;axis<k.length();axis++){
            for(int orbit=0;axis-orbit>=0 && axis+orbit<k.length();orbit++){
                if(k.charAt(axis-orbit)!=k.charAt(axis+orbit)){
                    break;
                }
                odd++;
            }
        }
        //even
        int even=0;
        for(double axis=0;axis<k.length();axis++){
            for(double orbit=0.5;axis-orbit>=0 && axis+orbit<k.length();orbit++){
                if(k.charAt((int)(axis+orbit))!=k.charAt((int)(axis-orbit))){
                    break;
                }
                even++;
            }
        }
        return even+odd;
    }
}
