package com.example.practiceCode.apr.StudentApp.code.leetcode;

public class LongestPalindromicSubstring {

    public String longestPalindrome(String s) {
        int max=0; String maxStr="";
        int left=0;
        while(left < s.length()){
            for(int i=0;i<=s.length();i++){
                if(i>=left){
                    String substr = s.substring(left,i);
                    String out= checkPalindromeWithLen(substr);
                    if(max < out.length()){
                        max=out.length();
                        maxStr = out;
                    }
                }
            }
            left++;

        }
        return maxStr;

    }
    String checkPalindromeWithLen(String s){
        StringBuffer sb = new StringBuffer(s);
        String rev=  sb.reverse().toString();
        if(rev.equals(s)){
            return s;
        }
        return "";
    }

    public static void main(String[] args) {
        LongestPalindromicSubstring longestPalindromicSubstring = new LongestPalindromicSubstring();
        String s= "a";
        String s1 = longestPalindromicSubstring.longestPalindrome(s);
        System.out.println(s1);
    }
}
