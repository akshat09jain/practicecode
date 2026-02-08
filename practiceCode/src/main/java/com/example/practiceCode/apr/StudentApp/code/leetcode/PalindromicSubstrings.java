package com.example.practiceCode.apr.StudentApp.code.leetcode;

public class PalindromicSubstrings {
    static int count=0;
    static int maxLen=0;
    static int begin=0;
    public static void main(String[] args) {
        //Input: s = "abc"
        //Output: 3
        //Explanation: Three palindromic strings: "a", "b", "c".
        //Example 2:

        String s ="abba";
        int n=s.length();

        for(int i=0;i<n;i++){
            expandRange(s,i,i);
            expandRange(s,i,i+1);
        }
        System.out.println(maxLen);
        System.out.println(begin);

        System.out.println(s.substring(begin,maxLen+begin));

    }
    public static void expandRange(String s, int start, int end){
        while(start>=0 && end<s.length() && s.charAt(start)==s.charAt(end)){
            System.out.println(s.substring(start,end+1));
            start--;
            end++;
            count++;
        }
        int len = (end-1) -(start+1)+1;

        if(maxLen<len){
            maxLen=len;
            begin = start+1;

        }
    }
}
