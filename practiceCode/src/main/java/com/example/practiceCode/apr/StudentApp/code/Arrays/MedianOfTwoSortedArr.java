package com.example.practiceCode.apr.StudentApp.code.Arrays;

import java.util.Arrays;
import java.util.stream.IntStream;

public class MedianOfTwoSortedArr {
    public static void main(String[] args) {

        //Find the median of two sorted arrays of equal size.
        //Input: [1, 3, 8, 9, 15] , [7, 11, 19, 21, 18]
        //Output: 11


        int arr[] ={1, 3, 8, 9, 15};
        int brr[]={7, 11, 19, 21, 18};
        int n1= arr.length;
        int n2= brr.length;

        Arrays.sort(arr);
        Arrays.sort(brr);

    /*    for(int i:brr){
            System.out.print(i+" ");
        }*/

        int c[] = new int[n1+n2];

        for(int i=0;i<n1;i++){
            c[i]=arr[i];
        }

        for(int i=0;i<(n2);i++){
            c[n1+i]=brr[i];
        }

        for(int i:c){
            System.out.print(i+" ");
        }


    }
}
