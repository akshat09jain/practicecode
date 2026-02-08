package com.example.practiceCode.Jan;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class TestStream {
    public static void main(String[] args) {
        int  nums[]= {4,5,6,7,0,1,2}, target = 0;


       Arrays.stream(nums).boxed().collect(Collectors.groupingBy(c -> c, Collectors.counting()))
                .entrySet()
                        .stream()
                                .map(v->v.getValue())
                                        .filter(k->k>1)
                                                .count();

        IntStream.range(0,nums.length)
                .filter(x->nums[x]==target)
                .findFirst()
                .orElse(-1);


        Map<String, List<String>> map = new HashMap<>();
        map.put("a",new ArrayList<>());
map.get("a").add("v");
        map.get("a").add("mv");
String s="abc";

        String string = s.chars().mapToObj(c -> (char) c).sorted().toString();

        System.out.println(map);


    }
}
