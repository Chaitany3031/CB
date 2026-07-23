package com.dailycodework.Lec31;

import java.util.Stack;

public class Maximal_Rectangle {
    public static void main(String[] args) {
        char k[][] = {{'0'}};
        int ans = 0;
        int[] arr = new int[k[0].length];
        for(int i=0;i<k.length;i++){
            for(int j=0;j<k[0].length;j++){
                if(k[i][j]=='1'){
                    arr[j]++;
                }else{
                    arr[j]=0;
                }
            }
            ans = Math.max(ans,Histogram(arr));
        }
        System.out.println(ans);
    }
    public static int Histogram(int[]arr){
        Stack<Integer> st = new Stack<>();
        int area = 0;
        for(int i=0;i<arr.length;i++){
            while(!st.isEmpty() && arr[i]<arr[st.peek()]){
                int r = i;
                int h = arr[st.pop()];
                if(st.isEmpty()){
                    area = Math.max(area,h*r);
                }else{
                    int l = st.peek();
                    area = Math.max(area,h*(r-l-1));
                }
            }
            st.push(i);
        }

        int r = arr.length;
        while(!st.isEmpty()){
            int h = arr[st.pop()];
            if(st.isEmpty()){
                area = Math.max(area,h*r);
            }else{
                int l = st.peek();
                area = Math.max(area,h*(r-l));
            }
        }
        return area;

    }
}
