package com.example.practiceCode.apr.StudentApp.code.Arrays;

import java.util.HashMap;

public class PairsSum {
    public static void main(String[] args) {
        //Input: [1, 5, 7, -1] , x=6
        //Output: [(1, 5), (7, -1)]

        int arr[] ={1, 5, 7, -1};
        int sum=6;
        int n=arr.length;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<n;i++){
            int missingNum = sum-arr[i]; //1
            if(map.containsKey(missingNum)){
                System.out.print("Found "+ arr[i]+ "+"+missingNum);
                System.out.println();

            }
            else {
                map.put( arr[i],i);
            }
        }
    }
}
