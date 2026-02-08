package com.example.practiceCode.apr.StudentApp.code.leetcode;

public class Numberof1bits {
    public static void main(String[] args) {
        //Input: n = 11

        int n=11;
        int count=0;
        while(n>0){
            int out=n&1;
            if(out==1){
                count++;
            }
            n=n>>1;
        }

        System.out.println(count);
    }
}
