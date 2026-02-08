package com.example.practiceCode.apr.StudentApp;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class StreamCode {
    public static void main(String[] args) {
        String s = "Akshat";
        String collect = s.chars().mapToObj(c -> (char) c).map(c -> c.toString().toUpperCase()).collect(Collectors.joining());
        System.out.println(collect);


        List<Integer> list =List.of(1,2,3,4,5);
        int sum = list.stream().mapToInt(x -> (int) x).sum();
        System.out.println(sum);
        System.out.println(list.stream().filter(x->x>3).count());
        Set<Integer> collect1 = list.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toSet());
        System.out.println(collect1);
        Integer i = list.stream().max(Integer::compare).orElse(null);
        System.out.println(i);
    }
}
