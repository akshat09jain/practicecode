package com.example.practiceCode.apr.StudentApp.code.Arrays;

import java.util.ArrayList;
import java.util.List;

public class PrintSubArrWith0Sum {
    public static void main(String[] args) {

        //9. Print all subarrays with 0 sum.
        //Input: [6, 3, -1, -3, 4, -2, 2, 4, 6, -12, -7]
        //Output: Multiple subarrays
        List<List<Integer>> list = new ArrayList<>();

        int arr[] = {6, 3, -1, -3, 4, -2, 2, 4, 6, -12, -7};
        int n= arr.length;
        for(int i=0;i<n;i++){
            int sum=0;
            int left=i;
            while (left<n){
                sum=sum+arr[left];
                if(sum==0){
                    print0Sum(arr,i,left,list);
                }
                left++;
            }
        }
        System.out.println(list);
    }

    private static void print0Sum(int[] arr, int start, int end, List<List<Integer>> list) {
        List<Integer> out = new ArrayList<>();

        for(int i=start;i<=end;i++){
            out.add(arr[i]);
        }
        list.add(out);

    }
}
