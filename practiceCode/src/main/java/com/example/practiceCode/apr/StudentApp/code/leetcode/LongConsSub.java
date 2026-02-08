package com.example.practiceCode.apr.StudentApp.code.leetcode;

import java.util.ArrayList;
import java.util.HashSet;

public class LongConsSub {
    public static void main(String[] args) {
        //Input: nums = [100,4,200,1,3,2]
        //Output: 4
        //Explanation: The longest consecutive elements sequence is [1, 2, 3, 4]. Therefore its length is 4.

        int nums[] ={0,3,7,2,5,8,4,6,0,1};
        int n = nums.length;
        HashSet<Integer> set = new HashSet<>();
        for(int i=0;i<n;i++){
            set.add(nums[i]);
        }
        int maxlen=0;
        ArrayList<Integer> list = new ArrayList<>(set);
        for(int i=0;i<list.size();i++){
            if(!set.contains(nums[i]-1)){
                int start = list.get(i);
                int len=0;
                while(set.contains(start+1)){
                     start++;
                    len++;
                    maxlen=Math.max(maxlen,len);

                }
            }

        }

        System.out.println(maxlen);
    }
}
