package com.example.practiceCode.August;

import jakarta.persistence.criteria.CriteriaBuilder;

import java.util.*;
import java.util.stream.Collectors;

public class subarray_sum_closest {
    public static void main(String[] args) {
        //Example 1 Input: [1, -3, 2, 1, -1] Output: (1, 2)
        //Example 2 Input: [4, -1, 2, -3, 5] Output: (1, 3)
        //Example 3 Input: [2, 3, -4, 1, -1, 6] Output: (2, 4)
        //Additional Notes
        //Step 1 : created prefix arr

        int arr[]={4, -1, 2, -3, 5};
        int n= arr.length;

        int prefix[] = new int[n];

        prefix[0]=arr[0];
        for(int i=1;i<n;i++){
            prefix[i]=prefix[i-1]+arr[i];
        }
        for(int i=0;i<n;i++){
            System.out.print(" "+prefix[i]);
        }

        //step2 : storing them in key value pair for storing their index

        HashMap<Integer, List<Integer>> map = new HashMap<>();
        for(int i=0;i<n;i++){

            if(map.containsKey(prefix[i])){
                map.get(prefix[i]).add(i);
            }
            else {
                List<Integer> list = new ArrayList<>();
                list.add(i);
                map.put(prefix[i],list);
            }
        }
        System.out.println();
        System.out.println(map);


        Map<Integer, List<Integer>> sortedMap = map.entrySet().stream().sorted((x, y) -> x.getKey() - y.getKey())
                .collect(Collectors.toMap(p -> p.getKey(), p -> p.getValue(),(m,l)->m,
                        LinkedHashMap::new));

        System.out.println(sortedMap);

        int minDiff=Integer.MAX_VALUE;
        int leftPrefix = 0, rightPrefix = 0;

        List<Integer> list= new ArrayList<>(sortedMap.keySet());
        System.out.println(list);
        for(int i=0;i<list.size()-1;i++){
            int diff = list.get(i+1)-list.get(i);
            if(diff<minDiff){
                minDiff=diff;
                leftPrefix=list.get(i);
                rightPrefix=list.get(i+1);
            }
        }

        List<Integer> list1 = sortedMap.get(leftPrefix);
        List<Integer> list2 =  sortedMap.get(rightPrefix);
        int i1=list1.get(0);
        int i2=list2.get(0);

        int start = Math.min(i1,i2)+1;
        int end = Math.max(i1,i2);
        System.out.println("Subarray with sum closest to zero is from index " + start + " to " + end);



    }
}
