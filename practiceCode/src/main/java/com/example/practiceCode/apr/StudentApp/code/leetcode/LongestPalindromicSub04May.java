package com.example.practiceCode.apr.StudentApp.code.leetcode;

public class LongestPalindromicSub04May {
    static int maxLen;
    static int startBit;
    public static void main(String[] args) {

        //Input: s = "babad"
        //Output: "bab"
        //Explanation: "aba" is also a valid answer.

        String s ="babad";

        int start= 0;
        int len1=0;
        int len2=0;
        //int
        for(int i=0;i<s.length();i++){
              expandRange(s,i,i);
              expandRange(s,i,i+1);
        }

        System.out.println(s.substring(startBit,maxLen+startBit));

    }
   public static void  expandRange(String s, int start, int end){
        while(start>=0 && end<s.length() &&  s.charAt(start)==s.charAt(end)){
            start--;
            end++;
        }
        if(maxLen< end-start-1) {
            maxLen = end - start - 1;
            startBit = start+1;
        }

    }
}
