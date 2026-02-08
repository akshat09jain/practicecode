package com.example.practiceCode.apr.StudentApp.code.Arrays;

public class Sortarr012 {
    public static void main(String[] args) {

        //Input: [0, 1, 2, 1, 0, 2, 0, 1]
        //Output: [0, 0, 0, 1, 1, 1, 2, 2]

        int arr[] ={0, 1, 2, 1, 0, 2, 0, 1};
        int n= arr.length;
        int zero=0;
        int one=0;
        int two=0;

        for (int i=0;i<n;i++){
            if(arr[i]==0) zero++;
            if(arr[i]==1) one++;
            if(arr[i]==2) two++;
        }

        for(int i=0;i<zero;i++){
            arr[i]=0;
        }
        for(int i=zero;i<one+zero;i++){
            arr[i]=1;
        }
        for(int i=one+zero;i<n;i++){
            arr[i]=2;
        }

        for (int i=0;i<n;i++){
            System.out.print(" "+arr[i]);
        }
    }
}
