package com.example.practiceCode.apr.StudentApp.code.Arrays;

public class MoveZerosToEnd {
    public static void main(String[] args) {
        //Input: [0, 1, 0, 3, 12]
        //Output: [1, 3, 12, 0, 0]


        int arr[] = {0, 1, 0, 3, 12};
        int out[]=new int[arr.length];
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


        /*for(int i=0;i<n;i++){
            if(arr[i]==0){
                count++;
            }
        }
        int j=0;
        System.out.println(count);
        for (int i=0;i<n ;i++){
            if(arr[i]!=0){
                out[j]=arr[i];
                j++;
            }
        }
        for(int i=count+1;i<n;i++){
            out[i]=0;
        }
*/
        for(int i=0;i<n;i++){
            System.out.print(" "+arr[i]);
        }
    }
}
