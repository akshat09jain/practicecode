package com.example.practiceCode.apr.StudentApp.code.leetcode;

public class CountingBits {
    public static void main(String[] args) {

        //Input: n = 2
        //Output: [0,1,1]
        //Explanation:
        //0 --> 0
        //1 --> 1
        //2 --> 10

        //8421
        //010

        int n=2;
        int res[]= new int[n+1];

        for(int j=0;j<=n;j++) {
            int count = 0;
            int i=j;
            while (i > 0) {
                int num = (i & 1);
                count = count + num;
                i=i>>1;
            }
            res[j]=count;
        }
        for(int i=0;i<=n;i++){
            System.out.println(res[i]);

        }
    }

}
