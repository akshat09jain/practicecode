package com.example.practiceCode.apr.StudentApp.code.Arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class SortBasedOnFreq {
    public static void main(String[] args) {

        //16. Sort an array based on frequency of elements.
        //Input: [4, 5, 6, 5, 4, 3]
        //Output: [4, 4, 5, 5, 6, 3]

        int arr[] ={4, 5, 6, 5, 4, 3};

        List<Map.Entry<Integer, Long>> collect = Arrays.stream(arr).boxed().collect(Collectors.groupingBy(c -> c, Collectors.counting())).entrySet().stream().collect(Collectors.toList());
        System.out.println(collect);
        List<Map.Entry<Integer, Long>> list = Arrays.stream(arr).boxed().collect(Collectors.groupingBy(c -> c, Collectors.counting())).entrySet()
                .stream().sorted((x, y) -> Math.toIntExact(y.getValue() - x.getValue()))
                .toList();

        List<Integer> out = new ArrayList<>();
        for(int i=0;i<list.size();i++){

            Integer key = list.get(i).getKey();
            Long value = list.get(i).getValue();

            for(int j=0;j<value;j++){
                out.add(key);
            }
        }

        System.out.println(out);



    }
}
