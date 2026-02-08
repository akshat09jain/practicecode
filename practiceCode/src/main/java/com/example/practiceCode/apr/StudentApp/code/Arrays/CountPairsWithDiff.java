package com.example.practiceCode.apr.StudentApp.code.Arrays;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class CountPairsWithDiff {
    public static void main(String[] args) {

        //Input: [1, 5, 3, 4, 2] , diff=3
//Output: 2 (pairs: (1,4), (2,5))

        int arr[] ={1, 5, 3, 4, 2};
        int diff=3;
        List<List<Integer>> out = new ArrayList<>();
        int n=arr.length;

        for(int i=0;i<n;i++){
            int left=0;
            while (left<n ){
                if(arr[left]-arr[i] ==diff){
                    List<Integer> list = new ArrayList<>();
                    list.add(arr[i]);
                    list.add(arr[left]);
                    out.add(list);
                }
                left++;
            }
        }
        System.out.println(out);


       /* int res=6;
        for(int i=0;i<n;i++){
            int sum=0;
            int left=i;
            while (left<n && sum<res){
                sum=sum+arr[left];
                left++;
            }
            if(sum==res){
                List<Integer> l = new ArrayList<>();
                l.add(i);
                l.add(left-1);
                out.add(l);
            }
        }*/
    }
}
