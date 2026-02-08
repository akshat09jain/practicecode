package com.example.practiceCode.apr.StudentApp.code.leetcode;

public class MaxProdSubarray {
    public static void main(String[] args) {
        int arr[] ={-2,0,-1};

        /*
            1) if all numbers are positive > product of all is max
            2) even number of negative nums > product of all is max
            3) odd number of negative : now except that negative number go backward and forward and find max subarray (prefix , suffix)
            4) for 0 , while doing prefix and suffix , we make prefix=1 or suffix =1
         */


        int max=0;
        int ans=0;
        int prefix=1,suffix=1;
        for(int i=0;i< arr.length;i++){

            if(prefix==0){
                prefix=1;
            }
            if(suffix==0){
                suffix=1;
            }
            suffix = suffix * arr[arr.length - i - 1];
            prefix=prefix*arr[i];

            max=Math.max(prefix,suffix);
            ans=Math.max(ans,max);

        }
        System.out.println(ans);
    }
}
