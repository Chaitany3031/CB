package com.dailycodework.Lec8;

import java.util.Scanner;

/*
1
5
1 1 1 2 2
11
 */

public class Maximum_In_Array {
    public static void main (String[] args) throws java.lang.Exception
    {
        Scanner ck = new Scanner(System.in);
        int k = ck.nextInt();

        while (k-- > 0) {
            int kc = ck.nextInt();
            int[] kxvx = new int[kc];

            for (int i = 0; i < kxvx.length; i++) {
                kxvx[i] = ck.nextInt();
            }
            System.out.println(max(kxvx));

        }

    }
    public static int max(int[]kxvx){
        int maxi = Integer.MIN_VALUE;
        for(int i=0;i<kxvx.length;i++){
            maxi=Math.max(maxi,kxvx[i]);
        }
        return maxi;
    }
}
