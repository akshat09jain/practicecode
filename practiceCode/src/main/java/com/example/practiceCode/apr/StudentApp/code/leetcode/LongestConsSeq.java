package com.example.practiceCode.apr.StudentApp.code.leetcode;

import java.util.HashSet;

public class LongestConsSeq {
    public static void main(String[] args) {

        int nums[] ={0,3,7,2,5,8,4,6,0,1};
        //Input: nums = [100,4,200,1,3,2]
        //Output: 4
        //Explanation: The longest consecutive elements sequence is [1, 2, 3, 4]. Therefore its length is 4.

        HashSet<Integer> set = new HashSet<>();
        for(int i=0;i< nums.length;i++){
                set.add(nums[i]);
        }
        int start=0;
        int count;
        int maxCount=0;
        for(int i=0;i< nums.length;i++){
            if(!set.contains(nums[i]-1)){
                 start=nums[i];
            }
            count=0;
            while(set.contains(start)){
                start++;
                count++;
            }
             maxCount = Math.max(maxCount,count);
        }
        System.out.println(maxCount);
           }
}
