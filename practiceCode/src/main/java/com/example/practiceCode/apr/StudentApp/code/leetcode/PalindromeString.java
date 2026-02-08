package com.example.practiceCode.apr.StudentApp.code.leetcode;

public class PalindromeString {
    public static void main(String[] args) {

        String s ="babad";
        StringBuffer sb = new StringBuffer(s);
        StringBuffer reverse = sb.reverse();
        System.out.println( reverse.toString().equals(s));
        System.out.println(s.substring(1,0));
    }
}
