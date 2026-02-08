package com.example.practiceCode.nov;

public class StringQuestion {
    public static void main(String[] args) {
        String s1="av";
        String s2="av";

        String s3=new String("av");

        System.out.println(s1==s3);
        System.out.println(s1.equals(s3));
        System.out.println(s1.intern() == s3.intern());
    }
}
