package com.example.practiceCode.apr.StudentApp.code.Arrays;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public class ArrayIntersection {
    public static void main(String[] args) {

        //Input: [1, 2, 2, 1] , [2, 2]
        //Output: [2, 2]

        int arr[]={1, 2, 2, 1};
        int brr[]={2,2,3};


        List<Integer> list1 = Arrays.stream(arr).boxed().toList();
        List<Integer> list2 = Arrays.stream(brr).boxed().toList();
        List<Integer> list = list1.stream().filter(list2::contains).toList();
        System.out.println(list);
        //List<Integer> list3 = list1.stream().filter(list2::contains).toList();


        //8. Find the union of two arrays.
        //Input: [1, 2, 2, 1] , [2, 3]
        //Output: [1, 2, 3]

        HashSet<Integer> set = new HashSet<>();

        for(int i=0;i< arr.length;i++){
            set.add(arr[i]);
        }
        for(int i=0;i< brr.length;i++){
            set.add(brr[i]);
        }

        System.out.println(set);



    }
}
