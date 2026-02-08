package com.example.practiceCode.apr.StudentApp.code.Arrays;

public class RearrangeArray {
    public static void main(String[] args) {
        // Rearrange an array so that arr[i] becomes arr[arr[i]] .
        //Input: [4, 0, 2, 1, 3]
        //Output: [3, 4, 2, 0, 1]

        int arr[]={2, 0, 1, 4, 5, 3};

        int n=arr.length;
        int brr[]= new int[n];
        for(int i=0;i<n;i++){
            brr[i]=arr[arr[i]];
        }

        for(int i=0;i<n;i++){
            System.out.print(brr[i]+" ");
        }

        //        int arr[]={2, 0, 1, 4, 5, 3};
        for (int i = 0; i < n; i++) {
            // Rearrange the element only if it's not yet in its correct position
            while (arr[i] != i) {
                // Place the current element in its correct position
                int temp = arr[arr[i]];
                arr[arr[i]] = arr[i];
                arr[i] = temp;
            }
        }
        System.out.println();
        for (int i=0;i<n;i++){
            System.out.print(" "+arr[i]);
        }
    }
}
