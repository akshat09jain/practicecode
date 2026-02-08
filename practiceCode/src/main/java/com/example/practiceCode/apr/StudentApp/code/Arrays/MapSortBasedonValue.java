package com.example.practiceCode.apr.StudentApp.code.Arrays;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class MapSortBasedonValue {
    public static void main(String[] args) {

        Map<Integer,Integer> map = new HashMap<>();

        map.put(1,2);
        map.put(2,5);
        map.put(3,1);
        map.put(4,0);
        map.put(5,9);
        map.put(6,8);

        Map<Integer, Integer> collect = map.entrySet().stream().sorted((x, y) -> x.getValue() - y.getValue())
                .collect(Collectors.toMap(
                        x -> x.getKey(),
                        x -> x.getValue(),
                        (existing, replacement) -> existing,
                        LinkedHashMap::new));

        System.out.println(collect);
    }
}
