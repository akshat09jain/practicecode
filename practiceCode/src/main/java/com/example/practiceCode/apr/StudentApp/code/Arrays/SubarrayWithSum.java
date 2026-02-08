package com.example.practiceCode.apr.StudentApp.code.Arrays;

import java.util.ArrayList;
import java.util.List;

public class SubarrayWithSum {
    public static void main(String[] args) {

        //Input: [1, 4, 20, 3, 10, 5] , sum=33
        //Output: [20, 3, 10]
        List<List<Integer>> out = new ArrayList<>();

        int arr[] = {6, 3, -1, -3, 4, -2, 2, 4, 6, -12, -7};
        int n = arr.length;
        int k=0;
        int left=0;
        for(int i=0;i<n;i++){
            int sum=0;
            left=i;
            while(left<n){
                sum=sum+arr[left];
                if(sum>k){
                    break;
                }
                if(sum==k){
                    addSubarray(i,left,arr,out);
                }
                left++;
            }

                       }

    }

    private static void addSubarray(int i, int left, int[] arr, List<List<Integer>> out) {
        List<Integer> list = new ArrayList<>();
        for(int k=i;k<=left;k++){
            list.add(arr[k]);
        }
        out.add(list);

        System.out.println(out);
    }
}
