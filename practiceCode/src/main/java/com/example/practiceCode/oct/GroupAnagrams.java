package com.example.practiceCode.oct;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

public class GroupAnagrams {
    public static void main(String[] args) {

        String [] strs = {"eat","tea","tan","ate","nat","bat"};

        HashMap<String, List<String>> map = new HashMap<>();

        for(int i=0;i<strs.length;i++){
            String s= sortString(strs[i]);
            if(!map.containsKey(s)){
                map.put(s,new ArrayList<>());
            }
            map.get(s).add(strs[i]);
        }
        System.out.println(new ArrayList<>(map.values()));
    }

    private static String sortString(String str) {
      return   str.chars().mapToObj(c->(char)c).sorted().map(x->x+"").collect(Collectors.joining());
    }
}
