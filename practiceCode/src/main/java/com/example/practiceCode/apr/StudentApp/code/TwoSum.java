package com.example.practiceCode.apr.StudentApp.code;

import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;

import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;

public class TwoSum {
    public static void main(String[] args) {

        /*HashMap<String,List<String>> map= new HashMap<>();
            map.put("abv",new ArrayList<>());
*/
        int[] nums ={2,7,11,15};
        int target=9;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
          int  complement = target-map.get(i);
            if(map.containsKey(complement)){
                System.out.println("found "+ i + " "+map.get(complement));
            }
            map.put(i,nums[i]);
        }
    }
}
