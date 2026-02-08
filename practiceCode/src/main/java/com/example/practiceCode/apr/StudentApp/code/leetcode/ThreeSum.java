package com.example.practiceCode.apr.StudentApp.code.leetcode;

import java.util.*;

public class ThreeSum {
    public static void main(String[] args) {

        //Input: nums = [-1,0,1,2,-1,-4]
        //Output: [[-1,-1,2],[-1,0,1]]
        int nums[]={-1,0,1,2,-1,-4};
        int target=9;
        int n = nums.length;
        Set<List<Integer>> set = new HashSet<>();

        List<List<Integer>> output = new ArrayList<>();
        for(int i=0;i<n;i++){
            HashMap<Integer,Integer> map = new HashMap<>();
            for(int j=i+1;j<n;j++){
                int complement = -nums[i]-nums[j];
                if(map.containsKey(complement)){
                    List<Integer> list= new ArrayList<>();
                    list.add(nums[i]);
                    list.add(nums[j]);
                    list.add(complement);
                    Collections.sort(list);
                    set.add(list);
                 }
                map.put(nums[j],j);
            }
        }
        output.addAll(set);
        System.out.println(output);

    }
}
