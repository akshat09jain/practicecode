package com.example.practiceCode.dec;

import java.util.List;
import java.util.stream.Collectors;

public class MajorityElementFInder {
    public static void main(String[] args) {

        //Majority Element Finder
        //Problem Description: Given an array of integers, find the element that appears more than ⌊n/2⌋ times
        // where n is the length of the array. If such an element exists, return it. Otherwise, return -1.
        //Function Signature:
        //def majority_element(nums: List[int]) -> int:
        //
        //Input:
        //nums: List[int] – a list of integers (length ≥ 1)
        //Output:
        //int – the majority element if it exists; else -1
        //Examples:
        //majority_element([3, 3, 4])  # returns 3
        //majority_element([2, 2, 1, 1, 2, 2])  # returns 2
        //majority_element([1, 2, 3, 4])  # returns -1

        List<Integer> list =List.of(1, 2, 3, 4);
        int ans = majority_element(list);
        System.out.println(ans);

    }

    private static Integer majority_element(List<Integer> list) {
        int n=(list.size())/2;
        Integer i = list.stream().collect(Collectors.groupingBy(x -> x, Collectors.counting()))
                .entrySet().stream().filter(x -> x.getValue() > n).map(y -> y.getKey())
                .max((a, b) -> (a - b)).orElse(-1);
        return i;


    }
}
