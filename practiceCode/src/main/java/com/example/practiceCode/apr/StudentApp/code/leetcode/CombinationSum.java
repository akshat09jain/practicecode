package com.example.practiceCode.apr.StudentApp.code.leetcode;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class CombinationSum {
    public static void main(String[] args) {
        int arr[] ={2,3,6,7};


        int target=7;
        List<List<Integer>> out = new ArrayList<>();
        int start=0;

        findCombination(arr,start,target,out,new ArrayList<Integer>());
        System.out.println(out);


    }

    private static void findCombination(int[] arr, int start, int target, List<List<Integer>> out, ArrayList<Integer> midList) {
        if (target==0){
                out.add(new ArrayList<>(midList));
            return;
        }
        if(target<0 || start>=arr.length){
            return;
        }
        midList.add(arr[start]);
            //include
        findCombination(arr, start, target - arr[start],out, midList);


        midList.remove(midList.size() - 1);

        findCombination(arr, start+1, target , out, midList);


    }
}

