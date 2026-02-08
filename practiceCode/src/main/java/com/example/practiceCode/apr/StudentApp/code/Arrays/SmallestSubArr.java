package com.example.practiceCode.apr.StudentApp.code.Arrays;

public class SmallestSubArr {
    public static void main(String[] args) {
        //6. Find the smallest subarray with sum greater than a given value.
        //Input: [1, 4, 45, 6, 10, 19] , sum=51
        //Output: 3 (subarray: [4, 45, 6])

        int arr[] ={1, 4, 45, 6, 10, 19};
        int out =51;
        int n = arr.length;
        int left=0;
        int start=0;
        int end=0;
       int minsum=Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
             left=i;
            int sum=0;
            while (left<n){
                sum=sum+arr[left];
                if(sum>out){
                   // minsum=Math.min(minsum,sum);
                    if(minsum>sum){
                        minsum=sum;
                        start=i;
                        end=left;
                    }
                }
                left++;
            }
        }

        for(int i=start;i<=end;i++){
            System.out.print(" "+arr[i]);
        }
    }
}
