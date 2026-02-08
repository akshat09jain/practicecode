package com.example.practiceCode.apr.StudentApp.code.leetcode;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class topKFrequent {
    public static void main(String[] args) {

        int[] nums = {1,1,1,2,2,3};
        int k=3;


        List<Integer> collect = Arrays.stream(nums).boxed().collect(Collectors.groupingBy(z -> z, Collectors.counting()))
                .entrySet()
                .stream().sorted((x,y)-> Long.compare(y.getValue() , x.getValue()))
                .limit(2)
                .map(x -> x.getKey()).collect(Collectors.toList());
        int[] array = collect.stream().mapToInt(x -> x).toArray();

        System.out.println(array);
    }
}
