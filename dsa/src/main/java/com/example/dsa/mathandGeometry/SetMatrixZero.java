package com.example.dsa.mathandGeometry;

public class SetMatrixZero {
    public static void main(String[] args) {
//        int[][] matrix = new int[][]{{1, 0, 1}, {1, 0, 1}, {0, 1, 1}};
//        int[][] matrix = new int[][]{{1, 1, 1}, {1, 0, 1}, {1, 1, 1}};
        int extraCell = Integer.MIN_VALUE;
        int[][] matrix = new int[][]{{0, 1, 2, 0}, {3, 4, 5, 2}, {1, 3, 1, 5}};
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (matrix[i][j] == 0) {
                    if (i == 0)
                        extraCell = 0;
                    else{
                        matrix[i][0]=0;
                    }
                    matrix[0][j]=0;
                }
            }

        }
        for (int i = 1; i < matrix.length; i++) {
            for (int j = 1; j < matrix[i].length; j++) {
               if(matrix[i][0]==0){
                   matrix[i][j]=0;
               }
               if(matrix[0][j]==0){
                   matrix[i][j]=0;
               }
            }

        }
        if(matrix[0][0]==0){
            for(int i=0;i<matrix.length;i++){
                matrix[i][0]=0;
            }
        }

        if(extraCell==0){
            for(int i=0;i<matrix[0].length;i++){
                matrix[0][i]=0;
            }
        }



        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

    }
}
