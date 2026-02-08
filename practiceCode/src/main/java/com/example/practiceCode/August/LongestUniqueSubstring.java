package com.example.practiceCode.August;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

public class LongestUniqueSubstring {
    public static void main(String[] args) {

        List<Integer> list = new ArrayList<>();
        list.stream().mapToInt(x->(int) x).toArray();

        String s="cat";
        String s1 = s.replaceAll("[^A-Za-z0-9]", "");
        StringBuilder sb = new StringBuilder(s1);
        sb.reverse().toString().equals(s1);
        String collect = s.chars().mapToObj(c -> (char) c).sorted((x, y) -> x - y).map(p -> p + " ").collect(Collectors.joining());
        //Given a string, find the length of the longest substring without repeating characters.
        System.out.println(longest_unique_substring("abcabcbb")); // 3 ('abc')
        System.out.println(longest_unique_substring("bbbbb"));   // 1 ('b')
        System.out.println(longest_unique_substring("pwwkew"));  // 3 ('wke')
        System.out.println(longest_unique_substring(""));     // 0
        System.out.println(longest_unique_substring("abcdefg")); // 7 ('abcdefg')
    }

    private static int longest_unique_substring(String str) {

        int n=str.length();
        int maxLen=0;
        int left=0;

        HashSet<Character> set = new HashSet<>();
        for(int i=0;i<n;i++){  //abc cabc
            while (set.contains(str.charAt(i))){
                set.remove(str.charAt(left));  // left=3
                left++;
            }
            set.add(str.charAt(i));
            maxLen=Math.max(maxLen,i-left+1);
        }
        return maxLen;

    }
}
