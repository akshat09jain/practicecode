package com.example.practiceCode.apr.StudentApp.code.Arrays;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class rearrangePositiveNegative {
    public static void main(String[] args) {

        //Input: [1, 2, 3, -4, -1, 4]
        //Output: [1, -4, 2, -1, 3, 4]

        int arr[]={1, 2, 3, -4, -1, 4};
        int n = arr.length;

        List<Integer> evens = Arrays.stream(arr).boxed().filter(x -> x >0).collect(Collectors.toList());
        List<Integer> odds = Arrays.stream(arr).boxed().filter(x -> x <0).collect(Collectors.toList());

        System.out.print(evens);
        System.out.print(odds);
        int even=1,odd=1;
        arr[0]=  evens.get(0);
        arr[1]=odds.get(0);
        for(int i=2;i<arr.length;i++){
                if (even<evens.size() && i % 2 == 0) {
                    arr[i] = evens.get(even);
                    even++;
                } else if( odd<odds.size()){
                    arr[i] = odds.get(odd);
                    odd++;
                }
        }
        System.out.println();
        for (int i=0;i<n;i++){
            System.out.print(arr[i]+" ");

        }
    }
}
