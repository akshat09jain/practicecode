package com.example.practiceCode.sept;

import java.util.stream.Collectors;

public class Anagram {
    public static void main(String[] args) {
        String a = "Silent";
        String b= "Listen";

        StringBuilder sb1 = new StringBuilder(a.toLowerCase());
        StringBuilder sb2 = new StringBuilder(b.toLowerCase());

        String collect1 = a.toLowerCase().chars().mapToObj(c -> (char) c).sorted().map(x -> x + "").collect(Collectors.joining());
        String collect2 = b.toLowerCase().chars().mapToObj(c -> (char) c).sorted().map(x -> x + "").collect(Collectors.joining());

        System.out.println(collect2.equals(collect1));
    }
}
