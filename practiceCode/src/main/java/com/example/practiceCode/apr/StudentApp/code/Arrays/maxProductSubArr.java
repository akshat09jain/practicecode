package com.example.practiceCode.apr.StudentApp.code.Arrays;

public class maxProductSubArr {
    public static void main(String[] args) {
        //Input: [1, 20, -1, -30]
        //Output: 600

        int arr[]={1, 20, -1, -30};
        int n= arr.length;
        int max=0;
        int prefix=1,suffix=1;
        for(int i=0;i<n;i++){
            if(prefix==0){
                prefix=1;
            }
            if(suffix==0){
                suffix=1;
            }
            prefix=prefix*arr[i];
            suffix=suffix*arr[n-i-1];

            max=Math.max(max,Math.max(prefix,suffix));
        }
        System.out.println(max);
    }
}
