package com.example.practiceCode.apr;

import java.util.*;
import java.util.stream.Collectors;

public class codeaug {
    public static void main(String[] args) {
        //(D, 10), (B, 20), (A, 14), (C, 100)
        // this will a map and if we give a list of items like [B, A, G, C]
        // then it should be sorted in the order of DESC based on that map
//Take the input list ([B, A, G, C])
//
//Sort it (partially or fully) based on values defined in the key-value list
//
//If a key doesn’t exist in the key-value list (like G), handle it appropriately
//
//Produce an ordered output matching some rule
     //   [B, A, G, C] -> [C, B, A, G]  <----Expected O/P

        HashMap<Character,Integer> map = new HashMap<>();
        map.put('D',10);
        map.put('B',20);
        map.put('A',14);
        map.put('C',100);

        Map<Character, Integer> smap = map.entrySet().stream()
                .sorted((x, y) -> y.getValue() - x.getValue())
                .collect(Collectors.toMap(p -> p.getKey(),
                        p -> p.getValue(),
                        (q,w)->w,
                        LinkedHashMap::new));

        System.out.println(smap);
        List<Character> list = List.of('B', 'A', 'G', 'C');

        List<Character> out = new ArrayList<>();

        List<Character> res = smap.entrySet().stream().filter(x -> list.contains(x.getKey())).map(v -> v.getKey()).collect(Collectors.toList());

        List<Character> collect = list.stream().filter(x -> !smap.containsKey(x)).collect(Collectors.toList());
        res.addAll(collect);
        System.out.println(res);
    }
}
