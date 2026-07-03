package com.dailycodework.Doubt_Assignment_1_2;

import java.util.Scanner;

/*
1
2
88
-100
49
 */

public class Simple_Input {
    public static void main(String[] args) {
        //take input until overall sum not negative
        Scanner scan = new Scanner(System.in);
        int sum = 0;
        while(true){
        int n = scan.nextInt();
            sum+=n;
            if(sum<0){
                break;
            }
            System.out.println();
            System.out.print(n);
        }
    }
}
