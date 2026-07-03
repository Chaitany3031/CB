package com.dailycodework.Doubt_Assignment_1_2;

import java.util.Scanner;

public class Odd_Even_Rule_Delhi {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();//7532
        Odd_Even(n);
    }
    public static void Odd_Even(int car_no) {
        int even_sum = 0 ;
        int odd_sum = 0 ;
        while (car_no>0){
            int rem = car_no%10;
            if(rem%2==0){
                even_sum = even_sum + odd_sum;
            }else{
                odd_sum = odd_sum + even_sum;
            }
//            sum+=rem;
            car_no=car_no/10;
        }
        if (even_sum%4==0 || odd_sum%3==0){
            System.out.println("Yes");
        }
        else{
            System.out.println("No");
        }
    }
}
