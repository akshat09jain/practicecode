package com.example.practiceCode.apr.StudentApp.code.Arrays;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CommonElements {
    public static void main(String[] args) {
        //Input: [1, 5, 10] , [2, 3, 5] , [5, 6, 7]
        //Output: [5]

        int a[] = {1,5,10};
        int b[] = {1,5,210};
        int c[] = {4,5,100,1};

        List<Integer> list1 = Arrays.stream(a).boxed().toList();
        List<Integer> list2 = Arrays.stream(b).boxed().toList();
        List<Integer> list3 = Arrays.stream(c).boxed().toList();
        List<Integer> collect = list1.stream().filter(list2::contains).filter(list3::contains).collect(Collectors.toList());
        System.out.println(collect);

    }
}
