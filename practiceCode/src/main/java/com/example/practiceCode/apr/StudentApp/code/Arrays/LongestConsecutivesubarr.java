package com.example.practiceCode.apr.StudentApp.code.Arrays;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class LongestConsecutivesubarr {
    public static void main(String[] args) {

        //Input: [100,102, 4, 200, 1, 3, 2,5,6,7]
        //Output: 4 (sequence: 1, 2, 3, 4)

        int arr[] = {102, 44, 200, 101, 34, 2,5};
        HashSet<Integer> set = new HashSet<>();

        int n=arr.length;
        for(int i=0;i<n;i++){
            set.add(arr[i]);

        }
        List<Integer> list = new ArrayList<>(set);
        List<Integer> longestSubsequence = new ArrayList<>();
    int max=0;
        for(int i=0;i<list.size();i++){
            int curr=arr[i];
            if(!list.contains(arr[i]-1)){
                List<Integer> out = new ArrayList<>();
                out.add(curr);
                while(set.contains(curr+1)){
                    out.add(curr+1);
                    curr++;
                }
            //    max=Math.max(max,out.size());

                if(out.size()>max){
                    max=out.size();
                    longestSubsequence=out;
                }
            }
        }
        System.out.println(max);
        System.out.println(longestSubsequence);
    }
}
