package com.example.practiceCode.apr.StudentApp.code.leetcode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import static java.util.Arrays.stream;

public class LongestConsecutiveSubseq {
    public static void main(String[] args) {
        //Input: nums = [100,4,200,1,3,2]
        //Output: 4
        //Explanation: The longest consecutive elements sequence is [1, 2, 3, 4]. Therefore its length is 4.
        int arr[] ={100,4,200,1,3,2};
        List<Integer> list = stream(arr).boxed().toList();

/*        Integer i1 = IntStream.range(0, arr.length)
                .boxed()
                .filter(x -> list.get(x) == 1)
                .findFirst().orElse(null);
        System.out.println(i1);*/
        int count,max=0;
        int n= arr.length;
        HashSet<Integer> set = new HashSet<>();
        for(int i=0;i<n;i++) {
            set.add(arr[i]);
        }

        for(int i=0;i<set.size();i++){
            count=1;
            int element=arr[i];
            if(!set.contains(arr[i]-1)) {
                while (set.contains(element + 1)) {
                    element++;
                    count++;
                }
                max = Math.max(count, max);
            }

        }
        System.out.println(max);
    }
}
