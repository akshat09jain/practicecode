package com.example.practiceCode.apr.StudentApp.code;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamsDemo {
    public static void main(String[] args) {
        int num[] ={1,2,3,1};
        List<Long> collect = Arrays.stream(num).mapToObj(z -> (char) z)
                .collect(Collectors.groupingBy(c -> c, Collectors.counting()))
                .entrySet().stream().map(x -> x.getValue()).collect(Collectors.toList());

        System.out.println(collect);
        long count = Arrays.stream(num).mapToObj(z -> (char) z)
                .collect(Collectors.groupingBy(c -> c, Collectors.counting()))
                .entrySet().stream().map(x -> x.getValue()).filter(b -> b > 1).count();
        System.out.println(count);



    }

}
