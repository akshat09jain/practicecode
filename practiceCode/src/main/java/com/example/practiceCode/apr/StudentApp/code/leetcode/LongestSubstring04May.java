package com.example.practiceCode.apr.StudentApp.code.leetcode;

import java.util.HashSet;

public class LongestSubstring04May {
    public static void main(String[] args) {

        //Input: s = "abcabcbb"
        //Output: 3
        //Explanation: The answer is "abc", with the length of 3.


        String s = "pwwkew";
        int left=0;
        int max=0;
        String substring ="";
        int start=0;
        HashSet<Character> set = new HashSet<>();
        for(int i=0;i<s.length();i++){
            while(set.contains(s.charAt(i))){
                set.remove(s.charAt(left));
                left++;
            }

            if(max<i-left+1){
                max=i-left+1;
                start=left;
            }

            set.add(s.charAt(i));
        }
        System.out.println(max + " "+ s.substring(start,max+start));
    }
}
