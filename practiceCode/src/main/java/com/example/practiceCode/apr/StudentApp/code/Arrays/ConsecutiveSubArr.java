package com.example.practiceCode.apr.StudentApp.code.Arrays;

import java.util.ArrayList;
import java.util.HashSet;

public class ConsecutiveSubArr {
    public static void main(String[] args) {

        //Input: [100, 4, 200, 1, 3, 2]
        //Output: 4 (sequence: 1, 2, 3, 4)


        int arr[] ={100, 4, 200, 1, 3, 2};
        int n= arr.length;

        HashSet<Integer> set= new HashSet<>();
        for(int i=0;i<n;i++){
            set.add(arr[i]);
        }

        int max=0;
        ArrayList<Integer> list= new ArrayList<>(set);

        for(int i=0;i<list.size();i++){
            int count=1;
            if(!list.contains(arr[i]-1)){
                int left=i;
                while (left<n && list.contains(arr[left]+1)){
                        count++;
                        left++;
                }
                max=Math.max(max,count);
            }
        }
        System.out.println(max);

    }
}
