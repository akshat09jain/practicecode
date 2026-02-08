package com.example.practiceCode.sept;

import java.util.ArrayList;
import java.util.List;

public class Matrix2DSpriral {
    public static void main(String[] args) {
        //Input: [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
        //Output: [1, 2, 3, 6, 9, 8, 7, 4, 5] (spiral order)
         /*
            1 2 3
            4 5 6
            7 8 9
          */
        //Input: [[1, 2, 3, 4]]
        //Output: [1, 2, 3, 4] (no inner layers)
        //Input: [[1], [2], [3], [4]]
        //Output: [1, 2, 3, 4] (single column)
        int[][] matrix1 = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        List<Integer> list = Matrix2DSpriral.spiralOrder(matrix1);
        System.out.println(list);
    }

    private static List<Integer>   spiralOrder(int[][] matrix) {

        List<Integer> out = new ArrayList<>();

        //firstrow  : 1 2 3
        int top=0, bottom=matrix.length-1, right=matrix[0].length-1,left=0;

        while (top<=bottom && left<=right) {

            for (int i = left; i <= right; i++) {
                out.add(matrix[top][i]);  // 00 01 02
            }
            top++;



                //now top to down :  6 9
                for (int i = top; i <= bottom; i++) {
                    out.add(matrix[i][right]);  // 12 22
                }
                right--;


            //now add 8 ,7 : 21  20
if(top<=bottom) {
    for (int i = right; i >= left; i--) {
        out.add(matrix[bottom][i]);

        //now add 4  10
    }
    bottom--;
}


                if(left<=right) {

                    for (int i = bottom; i >= top; i--) {
                        out.add(matrix[i][left]);
                    }
                    left++;
                }

        }
        return out;
    }
}
