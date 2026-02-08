package com.example.practiceCode.apr.StudentApp.code.leetcode;

public class ClimbingStairs {

    //You are climbing a staircase. It takes n steps to reach the top.
    //
    //Each time you can either climb 1 or 2 steps. In how many distinct ways can you climb to the top?
    //
    //
    //
    //Example 1:
    //
    //Input: n = 2
    //Output: 2
    //Explanation: There are two ways to climb to the top.
    //1. 1 step + 1 step
    //2. 2 steps

    //1 1 way
    //2 2 ways
    //3  1 1 1  , 1 2 , 2 1    = 3 ways
    //4   1111,121,211,112,22   = 5 ways
    //5 11111,122,221,212,1211,1112,2111,1121 =8 ways


    //looks like fibonacci
    public static void main(String[] args) {
        int n=2;

        int a=0,b=1,sum=0;
       for(int i=0;i<n;i++){
           int temp=a+b;   //1 2
            a=b;  //1 1
            b=temp; //1
        }
        System.out.println(b);
    }




}
