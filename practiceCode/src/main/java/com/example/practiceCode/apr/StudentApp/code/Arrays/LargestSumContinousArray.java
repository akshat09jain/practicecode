package com.example.practiceCode.apr.StudentApp.code.Arrays;

public class LargestSumContinousArray {
    public static void main(String[] args) {
        int arr[]={-2, -3, 4, -1, -2, 1, 5, -3};
        int n= arr.length;

        //output=7

        //max sum subarray
        int prefix=0,suffix=0,max=0;
        for(int i=0;i<n;i++){

            if(prefix<0){
                prefix=0;
            }
            if(suffix<0){
                suffix=0;
            }
            prefix=prefix+arr[i];
            suffix=suffix+arr[n-i-1];
            max=Math.max(max,Math.max(prefix,suffix));
        }
        System.out.println(max);


    }
}
