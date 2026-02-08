package com.example.practiceCode.apr.StudentApp.code.Arrays;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Simple {
    public static void main(String[] args) {


        int arr[] ={3,4,5,6,9,3,0};

        //max

        Integer i = Arrays.stream(arr).boxed().max((a, b) -> (a - b)).orElse(-1);
        System.out.println(i);

        //min

        Integer i1 = Arrays.stream(arr).boxed().min((a, b) -> (a - b)).orElse(-1);
        System.out.println(i1);

        //rev
        List<Integer> list = IntStream.range(0, arr.length)
                .boxed()
                .map(x -> arr[arr.length - x - 1])
                .toList();
        System.out.println(list);

        //sum
        int sum = Arrays.stream(arr).sum();
        System.out.println(sum);

        //count even and odd

        List<Map.Entry<String, List<Integer>>> list1 = Arrays.stream(arr).boxed().collect(Collectors.groupingBy(x -> ((x % 2) == 0 ? "EVEN" : "ODD"))).entrySet().stream().toList();
        System.out.println(list1);

        //print alternate elements
        List<Integer> collect = IntStream.range(0, arr.length).boxed().filter(x -> x % 2 == 0).map(y->arr[y]).collect(Collectors.toList());
        System.out.println(collect);

        //second largest

        Integer i2 = Arrays.stream(arr).boxed().sorted(Collections.reverseOrder()).skip(1).findFirst().orElse(null);
        System.out.println(i2);

        //merge two sorted arrays
        int a[]={1,2,3}; int b[]={4,5,6};

        List<Integer> collect1 = IntStream.concat(Arrays.stream(a), Arrays.stream(b)).boxed().collect(Collectors.toList());
        System.out.println(collect1);


    }
}
