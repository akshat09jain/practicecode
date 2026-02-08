package com.example.practiceCode.sept;

import java.util.*;
import java.util.stream.Collectors;

public class MappingQuestion {
    public static void main(String[] args) {

        //Coding question -> (D, 10), (B, 20), (A, 14), (C, 100)
        //[B, A, G, C] -> [C, B, A, G]  <----Expected O/P

//(D, 10), (B, 20), (A, 14), (C, 100) this will a map and if we give a list of items like [B, A, G, C] then
// it should be sorted in the order of DESC based on that map
        Map<Character,Integer> map= new HashMap<>();
        map.put('D',10);
        map.put('B',20);
        map.put('A',14);
        map.put('C',100);

        List<Character> input = Arrays.asList('B', 'A', 'G', 'C');
        List<Character> collect = input.stream().sorted((x, y) ->
                map.getOrDefault(y, 0) - map.getOrDefault(x, 0)
        ).collect(Collectors.toList());

        System.out.println(collect);
    }
}
