package com.example.practiceCode.apr.StudentApp.code.Arrays;

public class MaxProdSubArr {
    public static void main(String[] args) {
        //Input: [6, -3, -10, 0, 2]
        //Output: 180

        int arr[] ={6, -3, -10, 0, 2};
        int n=arr.length;
        int max=0;
        int prefix=1,suffix=1,index=0,end=0;
        for(int i=0;i<n;i++){
            if(prefix==0){
                prefix=1;
                index=i;
            }
            if(suffix==0){
                suffix=1;
                end=n-1-1;
            }

            prefix=prefix*arr[i];
            if(prefix>max){
                max=prefix;
            }
            suffix=suffix*arr[n-i-1];

        }
        for(int i=index;i<=end;i++){
            System.out.print(" "+arr[i]);
        }
        System.out.println();
        System.out.println(max);
    }
}
