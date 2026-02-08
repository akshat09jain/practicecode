package com.example.practiceCode.apr.StudentApp.code.leetcode;

public class SumOf2Numbers {
    public static void main(String[] args) {
        int a=0;
        int b=5;
        int carry=0;
        //sum without using operator
        while(b!=0) {
            carry = (a & b) << 1;
            a= a ^ b;
            b=carry;
        }
        System.out.println(a);
    }
}
