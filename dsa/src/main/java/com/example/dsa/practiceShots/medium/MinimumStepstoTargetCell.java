package com.example.dsa.practiceShots.medium;

import java.util.ArrayDeque;
import java.util.Deque;

public class MinimumStepstoTargetCell {
    public static void main(String[] args) {
        int[][] grid = new int[][]{{3, 12, 0}, {0, 3, 8}};
        int[] target = new int[]{1, 2};
        int min_steps = Integer.MAX_VALUE;
        int rows = grid.length;
        int cols = grid[0].length;
        Deque<int[]> dq = new ArrayDeque<>();
        boolean[][] visited = new boolean[rows][cols];

        int[] outgoing = {1, 4, 8, 2};
        int[] incoming = {4, 1, 2, 8};

        System.out.println(12&8);
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                //up
                if ((grid[i][j] & 1) != 0) {
                    if (i == 0 && !visited[i][j]) {
                        dq.offer(new int[]{i, j});
                        visited[i][j] = true;
                    }
                }
                //right
                if ((grid[i][j] & 2) != 0) {
                    if (j == cols - 1 && !visited[i][j]) {
                        dq.offer(new int[]{i, j});
                        visited[i][j] = true;
                    }
                }
                //down
                if ((grid[i][j] & 4) != 0) {
                    if (i == rows - 1 && !visited[i][j]) {

                        dq.offer(new int[]{i, j});
                        visited[i][j] = true;
                    }
                }
                //left
                if ((grid[i][j] & 8) != 0) {
                    if (j == 0 && !visited[i][j]) {
                        dq.offer(new int[]{i, j});
                        visited[i][j] = true;
                    }
                }
            }
        }
        int directions[][] = new int[][]{{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        int steps = 1;
        while (!dq.isEmpty()) {
            int size = dq.size();
            for (int i = 0; i < size; i++) {
                int[] pair = dq.poll();
                if (pair[0] == target[0] && pair[1] == target[1]) {
                    min_steps = steps;
                    break;
                }
                int d = 0;
                for (int[] direction : directions) {
                    int new_r = pair[0] + direction[0];
                    int new_c = pair[1] + direction[1];
                    d++;
                    if (new_r < 0 || new_c < 0 || new_r >= rows || new_c >= cols || visited[new_r][new_c]) {
                        continue;
                    }
                    if ((grid[pair[0]][pair[1]] & outgoing[d-1]) != 0 && (grid[new_r][new_c] & incoming[d-1]) != 0) {

                        dq.offer(new int[]{new_r, new_c});
                        visited[new_r][new_c] = true;
                    }
                }
            }
            if (min_steps != Integer.MAX_VALUE) {
                break;
            }
            steps++;
        }
        System.out.println(min_steps);
    }
}
