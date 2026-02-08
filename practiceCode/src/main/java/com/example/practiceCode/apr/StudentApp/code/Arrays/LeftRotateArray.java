package com.example.practiceCode.apr.StudentApp.code.Arrays;

import static com.example.practiceCode.apr.StudentApp.code.Arrays.rightRotateArr.rotateArray;

public class LeftRotateArray {
    public static void main(String[] args) {

        //Input: [1, 2, 3, 4, 5]

        // 5 1 2 3 4
        //  4 5 1 2 3

        int arr[]={1,2,3,4,5};

        int k=2;
        int n= arr.length;

        int[] rotatedArray=rotateArray(0,k-1,arr);
        for(int i=0;i<n;i++){
            System.out.print(rotatedArray[i]+" ");

        }
        System.out.println();
        int[] ints1 = rotateArray(k, n-1, rotatedArray);
        for(int i=0;i<n;i++){
            System.out.print(ints1[i]+" ");

        }
        System.out.println();
        int[] ints = rotateArray(0 , n-1, ints1);
        for(int i=0;i<n;i++){
            System.out.print(ints[i]+" ");

        }
    }

    static int[] rotateArray(int start, int end, int[] arr) {
        while (start<end){
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;

            start++;
            end--;
        }
        return arr;
    }
}
