package com.dailycodework.Doubt_Assignment_1_2;

import java.util.Scanner;

public class Print_Armstrong_Numbers {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n1 = scan.nextInt();
        int n2 = scan.nextInt();
        for (int i=n1; i<=n2; i++){
        if(printArmstrong(i)){
            System.out.println(i);
        }
        }
    }
    public static boolean printArmstrong(int n){
        int cod = count_of_digits(n);
        int sum = 0;
        int p = n;
        while(n>0){
            int rem = n%10;
            sum = (int) (sum + Math.pow(rem,cod));
            n/=10;
        }
        if(sum==p){
            return true;
        }else{
            return false;
        }
    }
    public static int count_of_digits(int n){
        int c = 0;
        while(n>0){
            n/=10;
            c++;
        }
        return c;
    }
}
