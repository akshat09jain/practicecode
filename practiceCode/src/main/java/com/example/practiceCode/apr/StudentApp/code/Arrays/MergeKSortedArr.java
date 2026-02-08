package com.example.practiceCode.apr.StudentApp.code.Arrays;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class MergeKSortedArr {
    public static void main(String[] args) {

        //Input: [[1, 3, 5], [2, 4, 6], [0, 9, 10, 11]]
        //Output: [0, 1, 2, 3, 4, 5, 6, 9, 10, 11]

        int arr[] ={1,3,5}; int n=arr.length;
        int brr[] ={2,4,6};
        int crr[]={0,9,10,11};
        int a=arr.length;
        int b=brr.length;
        int c=crr.length;
        IntStream concat = IntStream.concat(IntStream.of(arr), IntStream.of(brr));
        IntStream concat1 = IntStream.concat(concat, IntStream.of(crr));
        List<Integer> collect = concat1.boxed().sorted().collect(Collectors.toList());
        System.out.println(collect);
      //  for(int i=0)
    }
}
