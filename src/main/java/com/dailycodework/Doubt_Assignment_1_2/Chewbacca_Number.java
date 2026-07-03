package com.dailycodework.Doubt_Assignment_1_2;

import java.util.Scanner;

public class Chewbacca_Number {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        long n = scan.nextLong();
        System.out.println(Chewbacca(n));
    }
    public static long Chewbacca(long n){
        long sum = 0 , mul = 1;
        while(n>9){
            long digit = n%10;
            if(digit>=5){
                digit = 9-digit;
            }
            sum+=digit*mul;
            mul*=10;
            n=n/10;
        }
        if(n==9 || n<=4){
            sum+=n*mul;
        }else{
            sum+=(9-n)*mul;
        }
        return sum;
    }
}
