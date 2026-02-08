package com.example.practiceCode.apr.StudentApp.code.Arrays;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class MaxOfAllSubArrofSizeK {
    public static void main(String[] args) {

        //Input: [1, 3, 1, 2, 0, 5] , k=3
        //Output: [3, 3, 2, 5]
        //For the input [1, 3, 1, 2, 0, 5] and k = 3:
        //
        //The subarrays of size 3 are:
        //[1, 3, 1] → Maximum = 3
        //[3, 1, 2] → Maximum = 3
        //[1, 2, 0] → Maximum = 2
        //[2, 0, 5] → Maximum = 5
        //Thus, the output is [3, 3, 2, 5].

        int arr[] = {1, 3, 1, 2, 0, 5};
        int n =arr.length;
        int k=3;

List<List<Integer>> out = new ArrayList<>();
        for(int i=0;i<n-2;i++){
            int left=i;
            List<Integer> list = new ArrayList<>();

            while(left<i+3 ){
                list.add(arr[left]);
                left++;
            }
            out.add(list);
        }
        System.out.println(out);

        List<Integer> collect = out.stream().map(x -> x.stream().max((p, y) -> (p - y)).orElse(null)).collect(Collectors.toList());
        //out.stream().m(x->x.stream()).max((x,y)->(y-x)).collect(Collectors.toSet());


        System.out.println(collect);
    }
}
