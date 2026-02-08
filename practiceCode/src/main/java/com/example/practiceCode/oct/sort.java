package com.example.practiceCode.oct;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class sort {
    public static void main(String[] args) {

    String[] strs={"eat","tea","tan","ate","nat","bat"};
        List<String> collect1 = Arrays.stream(strs).sorted().collect(Collectors.toList());
        System.out.println(collect1);

int nums[]={1,2,3,1};

        List<Integer> list=  Arrays.stream(nums)
                .mapToObj(x->(int)x)
                .collect(Collectors.groupingBy(z->z,Collectors.counting()))
                .entrySet()
                .stream()
                .sorted((p,y)-> (int) (y.getValue()-p.getValue()))
                .map(x->x.getKey())
                .limit(2)
                .collect(Collectors.toList());

        List<Map.Entry<Integer, Long>> collect2 = Arrays.stream(nums).mapToObj(x -> (int) x).
                collect(Collectors.groupingBy(c -> c, Collectors.counting()))
                .entrySet().stream().filter(x -> x.getValue() > 1).collect(Collectors.toList());

        System.out.println(collect2);
        List<List<String>> out = new ArrayList<>();

        for(int i=0;i<strs.length;i++){

            strs[i].chars().mapToObj(c -> (char) c).sorted().map(x -> x + "")
                    .collect(Collectors.joining(""));
        }

        String s ="akshat";
        String s1="tahska";
        StringBuilder sb= new StringBuilder(s);
        boolean equals = sb.reverse().toString().equals(s1);
        System.out.println(equals);

        int num[]={0,2,1,-1,9};

        List<Integer> collect = IntStream.range(0, num.length).boxed().filter(x -> num[x] == 0).collect(Collectors.toList());

        Arrays.stream(num).boxed().sorted().map(x->x).collect(Collectors.toList());

        Arrays.sort(num);
        for(int i=0;i<num.length;i++)
        {
        System.out.print(num[i]+" ");
        }
    }
}
