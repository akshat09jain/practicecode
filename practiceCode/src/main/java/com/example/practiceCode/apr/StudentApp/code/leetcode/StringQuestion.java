package com.example.practiceCode.apr.StudentApp.code.leetcode;

import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

public class StringQuestion {
    public static void main(String[] args) {

        String s ="aaabbccc";
        //a3b2c3
        String collect = s.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(z -> z, Collectors.counting()))
                .entrySet().stream().map(v -> v.getKey().toString() + v.getValue().toString()).collect(Collectors.joining());
        System.out.println(collect);


        String out="";
        int left=0;
        for(int i=0;i<s.length();i++){
            int count=0;
            while(left<s.length() && s.charAt(i)==s.charAt(left)){
                     left++;
                     count++;
            }
            out=out+s.charAt(i)+count;
        }
        System.out.println(out);
    }
}
