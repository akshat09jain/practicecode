package com.example.practiceCode.August;

public class MaxSumSubarr {
    public static void main(String[] args) {
        int arr[]={1,2,-4,0,-3,5,4,-8};
        int n=arr.length;
        int prefix=0;
        int suffix=0;
        int max=0;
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
