package com.dailycodework.Doubt_Assignment_1_2;

import java.util.Scanner;

public class Boston_Number {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n=scan.nextInt();
        System.out.println(is_boston(n));
    }
    public static int is_boston(int n){
        int sum_of_n = sum_of_digits(n);
        int i = 2;
        int sum = 0;
        while(n>1){
            if(n%i==0){
//                System.out.println(i);
                sum+=sum_of_digits(i);
                    n=n/i;
            }else{
                i++;
            }
        }
        if(sum==sum_of_n) {
            return 1;
        }
        return 0;
    }
    public static int sum_of_digits(int n){
        int sum=0;
        while(n>0){
            int rem =  n%10;
            sum+=rem;
            n=n/10;
        }
        return sum;
    }
}
