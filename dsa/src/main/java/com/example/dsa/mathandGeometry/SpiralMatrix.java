package com.example.dsa.mathandGeometry;

import java.util.ArrayList;
import java.util.List;

public class SpiralMatrix {
    public static void main(String[] args) {
//        int[][] matrix = new int[][]{{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}};
        int[][] matrix = new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int left = 0, right = matrix[0].length - 1, top = 0, bottom = matrix.length - 1;

        List<Integer> lst = new ArrayList<>();

        while (left <= right && top <= bottom) {
            if (top == bottom) {
                for (int i = left; i <= right; i++) {
                    lst.add(matrix[top][i]);
                }
                break;
            }

            if (left == right) {
                for (int i = top; i <= bottom; i++) {
                    lst.add(matrix[i][left]);
                }
                break;
            }
            int l = left;

            while (l < right) {
                lst.add(matrix[top][l]);

                l++;
            }
            int t = top;

            while (t < bottom) {
                lst.add(matrix[t][right]);

                t++;
            }
            int r = right;
            while (r > left) {
                lst.add(matrix[bottom][r]);
                r--;
            }
            int b = bottom;
            while (b > top) {
                lst.add(matrix[b][left]);
                b--;
            }
            left++;
            right--;
            top++;
            bottom--;


        }
        System.out.println(lst);
    }
}
