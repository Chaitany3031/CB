package com.dailycodework.Lec19;

public class Print_Subsequence {
   //main
   public static void main(String[] args) {
       String k = "abc";
       //recurse call
       print(k,"");//string to perform and concat
   }
   public static  void print(String k,String ck){
       //base case
       if(k.length()==0){
           System.out.println(ck);;
           return;
       }
       //to add (print)
       char kc = k.charAt(0);
       print(k.substring(1),ck);
       print(k.substring(1),ck+kc);
   }
}
