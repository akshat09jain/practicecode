package com.example.practiceCode.apr.StudentApp.code.Arrays;

import java.util.HashMap;
import java.util.HashSet;

public class TwoSum {
    public static void main(String[] args) {
        int num[]={2,7,11,15};
        int target=9;
        int[] ints = new int[num.length];
        HashMap<Integer,Integer> map = new HashMap<>();
        
        for (int i=0;i<num.length;i++){
            int complement=target-num[i];
            if(map.containsKey(complement)){
                ints = new int[]{i, map.get(complement)};
            }
            map.put(num[i],i);
        }

        System.out.println(ints);
        
    }
}
