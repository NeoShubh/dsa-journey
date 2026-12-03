package com.example.dsa.mathandGeometry;

public class RotateImage {
    public static void main(String[] args) {
//        int[][] matrix = new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int[][] matrix = new int[][]{{4, 8}, {3, 6}};

        int left = 0, right = matrix.length-1;

        while (left < right) {

            for (int i = 0; i < right - left; i++) {
                int top = left, bottom = right;

                int temp = matrix[top][left+i];
                matrix[top][left+i]=matrix[bottom-i][left];
                matrix[bottom-i][left]=matrix[bottom][right-i];
                matrix[bottom][right-i]=matrix[top+i][right];
                matrix[top+i][right]=temp;

            }
            left++;
            right--;
        }


    }

}
