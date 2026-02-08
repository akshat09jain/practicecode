package com.example.practiceCode.oct;

public class validpalindrome {
    public static void main(String[] args) {

        //Example 1:
        //
        //Input: s = "A man, a plan, a canal: Panama"
        //Output: true
        //Explanation: "amanaplanacanalpanama" is a palindrome.
        //Example 2:
        //
        //Input: s = "race a car"
        //Output: false
        //Explanation: "raceacar" is not a palindrome.
        //A phrase is a palindrome if, after converting all uppercase letters into lowercase letters and
        // removing all non-alphanumeric characters,
        // it reads the same forward and backward. Alphanumeric characters include letters and numbers.

        String s = "A man, a plan, a canal: Panama";

       String rev= s.toLowerCase().replaceAll("[^a-zA-Z0-9]","");
        StringBuilder sb = new StringBuilder(rev);

        System.out.println(rev);
        System.out.println(rev.equals(sb.reverse().toString()));
    }
}
