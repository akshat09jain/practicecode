package com.example.practiceCode.apr.StudentApp.code.leetcode;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class PartitionStringList {
    public static void main(String[] args) {
        //List : "A", "B", "C", "D", "E", "F", "G", "H"
        // Output: [[A, B, C], [D, E, F], [G, H]]
        //
        List<String> list = List.of("A", "B", "C", "D", "E", "F", "G", "H");



      //  list.stream().collect(Collectors.groupingBy(x->))
        List<List<String>> collect = IntStream.range(0, list.size())
                .boxed()
                .collect(Collectors.groupingBy(x -> x/ 3))
                .values().stream()
                .map(x -> x.stream().map(y -> list.get(y)).collect(Collectors.toList()))
                .collect(Collectors.toList());
        System.out.println(collect);

        List<List<String>> list1 = list.stream().collect(Collectors.groupingBy(x -> (list.indexOf(x) / 3))).values().stream().toList();
        System.out.println(list1);
    }
}
