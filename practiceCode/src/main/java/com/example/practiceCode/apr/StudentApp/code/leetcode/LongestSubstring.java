package com.example.practiceCode.apr.StudentApp.code.leetcode;

import java.util.HashSet;

public class LongestSubstring {
    public static void main(String[] args) {
        String s = "abcabcbb";
        int left=0,max=0;
        HashSet<Character> set = new HashSet<>();
        for(int i=0;i<s.length();i++){
            while(set.contains(s.charAt(i))){
                set.remove(s.charAt(left));
                left++;
            }
            max= Math.max(max,i-left+1);

            set.add(s.charAt(i));
        }
        System.out.println(max);
    }

}
