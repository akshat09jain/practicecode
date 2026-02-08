package com.example.practiceCode.apr.StudentApp.code.leetcode;

public class MaxSumSubarray {
    public static void main(String[] args) {

        int arr[] ={9,2,3,-1,-9,0,-4};

        int n= arr.length;


        //sum <0  pre and suff =0
        int prefix=0,suffix=0, max=0;

        for(int i=0;i<n;i++){
            if(prefix<0){
                prefix=0;
            }
            if(suffix<0){
                suffix=0;
            }

            suffix=suffix+arr[i];
            prefix=prefix+arr[n-i-1];
            max=Math.max(max,Math.max(suffix,prefix));
        }
        System.out.println(max);
    }
}
