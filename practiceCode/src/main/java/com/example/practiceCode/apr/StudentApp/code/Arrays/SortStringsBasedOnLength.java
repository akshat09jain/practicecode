package com.example.practiceCode.apr.StudentApp.code.Arrays;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SortStringsBasedOnLength {
    public static void main(String[] args) {
        //Sort an array of strings based on length.
        //Input: ["apple", "banana", "kiwi", "cherry"]
        //Output: ["kiwi", "apple", "cherry", "banana"]


        String arr[] = {"apple", "banana", "kiwi", "cherry"};

        int n= arr.length;

        List<String> collect = Arrays.stream(arr).sorted((x,y)->(x.length()-y.length())).collect(Collectors.toList());
        System.out.println(collect);
    }
}
