package com.example.practiceCode.apr.StudentApp.code.leetcode;

public class MaxProductSubArray {
    public static void main(String[] args) {

        int arr[] = {1,2,3,-1,2,5,0,9,-1,-2};
        int n= arr.length;


        int prefix=1,suffix=1, max=0;

        for(int i=0;i<n;i++){

            if(suffix==0){
                suffix=1;
            }
            if(prefix==0){
                prefix=1;
            }
            prefix=prefix*arr[i];
            suffix=suffix*arr[n-i-1];
            max=Math.max(max, Math.max(prefix,suffix));
        }
        System.out.println(max);
    }
}
