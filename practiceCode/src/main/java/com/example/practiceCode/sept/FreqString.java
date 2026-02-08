package com.example.practiceCode.sept;

import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

public class FreqString {
    public static void main(String[] args) {
        String s ="akshatjkta";
        List<Character> collect = s.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(x -> x, Collectors.counting()))
                .entrySet().stream().filter(p -> p.getValue() > 1)
                .map(f -> f.getKey())
                .collect(Collectors.toList());
        System.out.println(collect);

        List<String> list = List.of("hi","hello","hi","ok","hello");
        List<String> collect1 = list.stream().collect(Collectors.groupingBy(c -> c, Collectors.counting()))
                .entrySet().stream().filter(x -> x.getValue() > 1)
                .map(p -> p.getKey())
                .collect(Collectors.toList());


        System.out.println(collect1);
        HashSet<String> set = new HashSet<>();

    }
}
