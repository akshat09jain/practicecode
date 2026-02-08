package com.example.practiceCode.August;

import java.util.List;

public class MoveZeroEnd {
    public static void main(String[] args) {
        List<Integer> list =List.of(4,5,0,-1,7,8,0,9);
        int arr[] ={4,5,0,-1,7,8,0,9};
        int n= arr.length;

        int left=0;
        for(int i=0;i<n;i++){
            if(arr[i]!=0){
                arr[left]=arr[i];
                left++;
            }
        }
        for(int i=left;i<n;i++){
            arr[i]=0;
        }

        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
