package com.example.practiceCode.oct;

import java.util.ArrayList;
import java.util.List;

public class MergeSort {
    static List<Integer> list= new ArrayList<>();

    public static void main(String[] args) {
        int arr[] ={3,1,2,3,4,1,5,2,6,4};

        int start=0;
        int end=arr.length-1;
        mergeSort(start,end,arr);

        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }

    private static void mergeSort(int start, int end, int[] arr) {
        int mid =(start+end)/2;

        if(start==end){
            return;
        }
        mergeSort(start,mid,arr);
        mergeSort(mid+1,end,arr);
        mergeArr(start,end,mid,arr);
    }

    private static void mergeArr(int start, int end, int mid, int[] arr) {

        int left=start;
        int right=mid+1;
        int temp[]=new int[end-start+1];
        int k=0;
        while(left<=mid && right<=end){
            if(arr[left]<arr[right]){
                temp[k++]=arr[left++];
            }
            else {
                temp[k++]=arr[right++];

            }
        }
        while (left<=mid){
            temp[k++]=arr[left++];

        }
        while ( right<=end){
            temp[k++]=arr[right++];

        }
        for(int i=0;i<temp.length;i++){
            arr[start+i]=temp[i];
        }

    }
}
