package com.example.practiceCode.apr.StudentApp.code.leetcode;

import java.util.HashMap;
import java.util.HashSet;

public class TwoSum {
    public static void main(String[] args) {
        //Input: nums = [2,7,11,15], target = 9

        int arr[] ={2,7,11,15};
        int target =9;
        int[] ints = twoSum(arr, target);
        for(int i=0;i< ints.length;i++){
            System.out.println(ints[i] +" ");

        }

    }
    public static int[] twoSum(int[] nums, int target) {

        HashMap<Integer,Integer> map = new HashMap<>();
        int out[]={};
        for(int i=0 ;i<nums.length;i++){
            int complement = target-nums[i];
            if(map.containsKey(complement)){
                    out= new int[]{nums[i], complement};
            }
            map.put(nums[i],i);

        }
        return out;
    }

}
