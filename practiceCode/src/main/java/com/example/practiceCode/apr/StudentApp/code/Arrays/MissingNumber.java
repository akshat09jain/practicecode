package com.example.practiceCode.apr.StudentApp.code.Arrays;

public class MissingNumber {
    public static void main(String[] args) {
//Input: [1, 2, 4, 6, 3, 7, 8]
        int arr[] = {1, 2, 4, 6, 3, 7, 8}; //31
        int n=arr.length+1;
        int sum =n*(n+1)/2;  //28

        int arrsum=0;
        for(int i=0;i<arr.length;i++){
            arrsum=arrsum+arr[i];
        }
        System.out.println(sum-arrsum);

    }
}
