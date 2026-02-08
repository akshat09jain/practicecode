package com.example.practiceCode.sept;

import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class OptionalDemo {
    public static void main(String[] args) {
        String name = null; // currently null

        // This will throw NullPointerException
    //    System.out.println("Length: " + name.length());

        Optional<String> str = Optional.ofNullable(name);
        Set<Integer> collect = str.stream().map(x -> x.length()).collect(Collectors.toSet());
        System.out.println(collect);

        Optional<String> name1=Optional.of(name);
        Set<Integer> collect1 = name1.stream().map(x -> x.length()).collect(Collectors.toSet());
        System.out.println(collect1);
    }
}
