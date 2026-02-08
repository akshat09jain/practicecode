package com.example.practiceCode.oct;

import java.util.HashSet;

public class UniqueCharacterSubstring {
    public static void main(String[] args) {

        //Unique Character Substring
        //Problem Description
        //Given a string s, return the length of the longest substring without repeating characters.
        //Function Signature
        //def length_of_longest_substring(s: str) -> int:
        //Input
        //A single string s containing lowercase and/or uppercase English letters, digits, or symbols.
        //Output
        //An integer representing the length of the longest substring without repeating characters.
        //Examples
        //length_of_longest_substring("abcabcbb") => 3  # "abc"
        //length_of_longest_substring("bbbbb") => 1  # "b"
        //length_of_longest_substring("pwwkew") => 3  # "wke"
        //length_of_longest_substring("") => 0

       int len = length_of_longest_substring("");
        System.out.println(len);
    }

    private static int length_of_longest_substring(String s) {

        HashSet<Character> set = new HashSet<>();
        int n= s.length();
        int max=0;
        int left=0;

        for(int i=0;i<n;i++){
            while(set.contains(s.charAt(i))){
                set.remove(s.charAt(left));
                left++;
            }
            set.add(s.charAt(i));

          max= Math.max(max,i-left+1);
        }
        return max;
    }
}
