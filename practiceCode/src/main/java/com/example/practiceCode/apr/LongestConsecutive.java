package com.example.practiceCode.apr;

import java.util.HashSet;
import java.util.List;


public class LongestConsecutive {


    public static void main(String[] args) {
        List<Integer> list = List.of(1, 2, 0, 1);
        longest_consecutive(list);
//longest_consecutive([100, 4, 200, 1, 3, 2]) # returns 4 (sequence is [1, 2, 3, 4])
//longest_consecutive([0, 3, 7, 2, 5, 8, 4, 6, 0, 1]) # returns 9 (sequence is [0, 1, 2, 3, 4, 5, 6, 7, 8])
//longest_consecutive([1, 2, 0, 1]) # returns 3 (sequence is [0, 1, 2])
    }

    private static void longest_consecutive(List<Integer> list) {

        HashSet<Integer> set = new HashSet<>(list);
        int max=0;
        for(int i=0;i<list.size();i++){
            int element= list.get(i);
            int count=1;
            if(!set.contains(element-1)) {
                while (set.contains(element + 1)) {
                    element++;
                    count++;
                }
                max = Math.max(max, count);
            }
        }
        System.out.println(max);
    }
}
