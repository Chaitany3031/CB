package com.dailycodework.Lec31;

import java.util.Arrays;
import java.util.Stack;

public class NextGreaterElement {
    public static void main(String[] args) {
        int[] arr = {4,5,2,10};
        NGE(arr);
    }
    public static void NGE(int[]arr){
        Stack<Integer> st = new Stack<>();
        int[]ans = new int[arr.length];
        for(int i=0;i<arr.length;i++){
            while(!st.isEmpty() && arr[i]>arr[st.peek()]){
                ans[st.pop()]=arr[i];
            }
            st.push(i);
        }
        while (!st.isEmpty()){
            ans[st.pop()]=-1;
        }
        System.out.println(Arrays.toString(ans));
    }
}
