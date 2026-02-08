package com.example.practiceCode.apr.StudentApp.code.leetcode;

public class BuySellStock {
    public static void main(String[] args) {
        //Input: prices = [7,1,5,3,6,4]
        //Output: 5
        //Explanation: Buy on day 2 (price = 1) and sell on day 5 (price = 6), profit = 6-1 = 5.
        //Note that buying on day 2 and selling on day 1 is not allowed because you must buy before you sell.

        int arr[] = {7,6,4,3,1};
        int n= arr.length;

        int min= Integer.MAX_VALUE;
        int maxlen=0;
        for(int i=0;i<n;i++){
                if(min>arr[i]){
                    min=arr[i];
                }
               int val= arr[i]-min;
                 maxlen = Math.max(maxlen,val);
        }
        System.out.println(maxlen);
    }
}
