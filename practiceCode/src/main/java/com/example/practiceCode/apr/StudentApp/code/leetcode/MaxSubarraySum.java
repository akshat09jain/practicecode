package com.example.practiceCode.apr.StudentApp.code.leetcode;

public class MaxSubarraySum {
    public static void main(String[] args) {
        //using kadane algo
        // max=first elem , sum = 0
        //for loop
        //max=max(max,sum)
        //if(sum<0) then sum =-1;


        int arr[] ={1,3,-1,3,9};
        int sum =0;
        int max=arr[0];

        for(int i=0;i<arr.length;i++){
            sum=sum+arr[i];
            max=Math.max(max,sum);
            if(sum<0){
                sum=0;
            }
        }
        System.out.println(max);

    }
}
