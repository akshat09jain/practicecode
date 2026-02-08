package com.example.practiceCode.nov;

import java.util.ArrayList;
import java.util.List;

public class PalindromeCount {

     static int count =0;
     static int maxlen=0;
    static List<String> list = new ArrayList<>();

    public static void main(String[] args) {

        //min_cut("aab") # returns 1 ("aa", "b")
        //min_cut("a")   # returns 0 (entire string is a palindrome)
        //min_cut("abcbm") # returns 2 ("a", "bcb", "m")
        //Function Signature
        //def min_cut(s: str) -> int:
        //Input
        //A single string s consisting of lowercase English letters (1 <= len(s) <= 2000).
        //Output
        //An integer representing the minimum number of cuts needed.
         min_cut("aab");
        System.out.println(count);
        // min_cut("a");
       //  min_cut("abcbm");
        System.out.println(list);
    }

    private static void min_cut(String s) {
        for(int i=0;i<s.length();i++){
            findpalindrome(s,i,i);

            findpalindrome(s,i,i+1);
        }
    }

    private static void findpalindrome(String s, int start, int end) {
        while (start>=0 && end<s.length() && s.charAt(start)==s.charAt(end)){
           String out= s.substring(start,end+1);
           list.add(out);

            count++;
            start--;
            end++;
        }

    }
}
