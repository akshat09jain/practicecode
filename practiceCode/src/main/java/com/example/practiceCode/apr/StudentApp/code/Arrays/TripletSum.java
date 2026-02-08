package com.example.practiceCode.apr.StudentApp.code.Arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TripletSum {
    public static void main(String[] args) {

        //Find the triplet that sum to a given value.
        //Input: [12, 3, 4, 1, 6, 9] , sum=24
        //Output: (12, 3, 9)

        int arr[] ={12, 3, 4, 1, 6, 9};
        int n= arr.length;
        int res =11;


        for(int i=0;i<n;i++){
            int first=i;
            int second =i+1;
            int last=n-1;
           int sum=0;
            while(second<last) {
                int a= arr[first];
                int b=arr[second];
                int c= arr[last];
                 sum=a+b+c;
                if (sum == res) {
                    List<Integer> list = new ArrayList<>();
                    list.add(a);
                    list.add(b);
                    list.add(c);
                    System.out.println(list);
                    break;
                } else if (sum < res) {
                    second++;
                } else {
                    last--;
                }
            }
        }
    }
}
