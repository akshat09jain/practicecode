package com.example.practiceCode.apr;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class May07 {
    public static void main(String[] args) {

        System.out.println("hi");

       List<String> input = Arrays.asList("A", "B", "C", "D", "E", "F", "G", "H");
        int chunkSize = 3;
        int n= input.size();
        List<String> collect = IntStream.range(0, input.size())
                .boxed()
                .map(x -> (input.get(n - x-1)))
                .collect(Collectors.toList());
        System.out.println(collect);

        List<List<String>> list = input.stream().collect(Collectors.groupingBy(c -> (input.indexOf(c)/3)))
                                  .values().stream().toList();

        System.out.println(list);
    }
}
