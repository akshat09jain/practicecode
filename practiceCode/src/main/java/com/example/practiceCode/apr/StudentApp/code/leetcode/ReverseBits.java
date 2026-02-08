package com.example.practiceCode.apr.StudentApp.code.leetcode;

import java.math.BigInteger;

public class ReverseBits {
    public static void main(String[] args) {
        //Input: n = 00000010100101000001111010011100
        //Output:    964176192 (00111001011110000010100101000000)

        int n=43261596;
        int out=0;
        for(int i=0;i<31;i++){
            int rev= (n&1) << (31-i);
            out=out|rev;
            n=n>>1;
        }
        System.out.println(out);


    }
}
