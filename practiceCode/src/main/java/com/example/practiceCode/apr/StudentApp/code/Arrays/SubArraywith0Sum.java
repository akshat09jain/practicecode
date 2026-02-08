package com.example.practiceCode.apr.StudentApp.code.Arrays;

import java.util.ArrayList;
import java.util.List;

public class SubArraywith0Sum {
    public static void main(String[] args) {

        //Find if there is a subarray with 0 sum.
        //Input: [4, 2, -3, 1, 6]
        //Output: Yes (subarray: [2, -3, 1])
        List<List<Integer>> bbt = new ArrayList<>();


        int arr[]= {4, 2, -3, 1, 6};
        int n= arr.length;
        int res=0;
        //int sum=0;
        for(int i=0;i<n;i++){
            int left=i;
            int sum =0;
            while(left<n){
                sum=sum+arr[left];
                if(sum==0){
                    System.out.println("hi");
                    int start=i;
                    int end = left;
                    printOut(arr,start,end,bbt);

                }
                left++;
            }
        }

        System.out.println(bbt);
    }

    private static void printOut(int[] arr, int start, int end, List<List<Integer>> bbt) {
        List<Integer> out = new ArrayList<>();
        for(int i=start;i<=end;i++){
            out.add(arr[i]);
        }
        bbt.add(out);

    }
}
