package com.example.practiceCode.apr.StudentApp.code.leetcode;

import java.util.HashSet;

public class LongestConsecutiveSequence {
    public static void main(String[] args) {
        //Input: nums = [100,4,200,1,3,2]
        //Output: 4

        int nums[] ={0,3,7,2,5,8,4,6,0,1};
        int max=0;
        HashSet<Integer> set = new HashSet<>();

        for(int i=0;i<nums.length;i++){
            set.add(nums[i]);
        }

        for(int i=0;i<set.size();i++){
            if(!set.contains(nums[i]-1)){
                int start=nums[i];
                int len=1;

                while (set.contains(start+1)){
                    len++;
                    start++;
                }

                max = Math.max(max,len);

            }

        }
        System.out.println(max);
    }
}
