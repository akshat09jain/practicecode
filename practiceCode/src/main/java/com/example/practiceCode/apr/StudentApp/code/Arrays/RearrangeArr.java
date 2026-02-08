package com.example.practiceCode.apr.StudentApp.code.Arrays;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class RearrangeArr {
    public static void main(String[] args) {
        //Input: [1, 2, 3, -4, -1, 4]
        //Output: [1, -4, 2, -1, 3, 4]

//13. Rearrange the array in alternating positive and negative items.
        int arr[] ={1, 2, 3, -4, -1, 4};
        int n= arr.length;
        int brr[]= new int[n];

        for(int i=0;i<n;i++){
            int temp=arr[i];
            arr[i]=arr[i+1];
            arr[i+1]=temp;
        }
        List<Integer> positive = Arrays.stream(arr).boxed().filter(x -> x % 2 == 0).collect(Collectors.toList());
        List<Integer> negative = Arrays.stream(arr).boxed().filter(x -> x % 2 != 0).collect(Collectors.toList());
        for(int i=0;i<n;i++){
            if(i%2==0){
                int index=0;
                positive.get(index);
            }
        }
    }
}
