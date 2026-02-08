package com.example.practiceCode.apr.StudentApp.code.Arrays;

import org.hibernate.engine.internal.Collections;

import java.util.Arrays;
import java.util.Comparator;

public class KthLargestElement {
    public static void main(String[] args) {

        //Input: [3, 2, 1, 5, 6, 4] , k=2

        int arr[] = {3, 2, 1, 5, 6, 4};
        Integer i = Arrays.stream(arr).boxed().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElse(null);
        System.out.println(i);


    }
}
