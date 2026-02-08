package com.example.practiceCode.nov;

public class DigitSumPersistence {
    public static void main(String[] args) {
        //def digit_sum_persistence(n: int) -> int:
        //digit_sum_persistence(9876) ➞ 2
        //Step 1: 9+8+7+6 = 30
        //Step 2: 3+0 = 3 (single digit, 2 steps)
        //digit_sum_persistence(9) ➞ 0
        //digit_sum_persistence(34) ➞ 1

       int n= digit_sum_persistence(9876);
        System.out.println(n);


    }

    private static int digit_sum_persistence(int num) {
        int sum=0;
        int count=0;
        if(num<10){
            return 0;
        }


        while (num!=0){
            int rem =num%10;
            sum=sum+rem;
            num=num/10;
        }
        return 1+digit_sum_persistence(sum);

    }
}
