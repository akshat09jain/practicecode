package com.example.practiceCode.apr.StudentApp.code.leetcode;

import org.apache.arrow.flatbuf.Int;

import java.util.HashSet;
import java.util.Set;

public class TwoSum29 {
    public static void main(String[] args) {
        //Input: nums = [2,7,11,15], target = 9
        //Output: [0,1]
      String s ="ac";
  //    s.charAt(0)= new char('a');
        int nums[]={2,7,11,15};
        int target=9;
        HashSet<Integer> set = new HashSet<>();
        for(int i=0;i< nums.length;i++){
            set.add(nums[i]);
        }
        for(int i=0;i<nums.length;i++){
           int complement=target-nums[i];
           if(set.contains(complement)){
               System.out.println("found  " + complement + " + "+ nums[i]);
           }
        }
    }
}
