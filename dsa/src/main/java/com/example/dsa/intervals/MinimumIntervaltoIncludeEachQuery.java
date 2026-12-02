package com.example.dsa.intervals;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.PriorityQueue;

public class MinimumIntervaltoIncludeEachQuery {
    public static void main(String[] args) {
        int[][] arr = new int[][]{{1, 4}, {2, 4}, {3, 6}, {4, 4}};
        int[] queries = new int[]{2, 3, 4, 5};
        int[] sorted = queries.clone();
        Arrays.sort(sorted);
        int[][] intervals = Arrays.stream(arr).sorted(Comparator.comparing(a -> a[0])).toArray(int[][]::new);
        HashMap<Integer, Integer> mp = new HashMap<>();
        PriorityQueue<Cell> pq = new PriorityQueue<>(Comparator.comparingInt(Cell::getLength));
        int i = 0, n = intervals.length, j = 0;

        for (int q : sorted) {
            while (i < n && intervals[i][0] <= q) {

                pq.offer(new Cell(intervals[i][1] - intervals[i][0] + 1, intervals[i][1]));
                i++;
            }
            while (!pq.isEmpty() && pq.peek().getRightPoint() < q) {
                pq.poll();
            }
            mp.put(q, pq.isEmpty() ? -1 : pq.peek().getLength());
        }

        System.out.println(mp);
        int[] res = new int[queries.length];
        for (int k = 0; k < queries.length; k++) {
            res[k] = mp.get(queries[k]);
        }
        System.out.println(res);
    }

}


class Cell {

    int length;

    public int getRightPoint() {
        return rightPoint;
    }

    @Override
    public String toString() {
        return "Cell{" +
                "length=" + length +
                ", rightPoint=" + rightPoint +
                '}';
    }

    public Cell(int length, int rightPoint) {
        this.length = length;
        this.rightPoint = rightPoint;
    }

    public void setRightPoint(int rightPoint) {
        this.rightPoint = rightPoint;
    }

    public int getLength() {
        return length;
    }

    public void setLength(int length) {
        this.length = length;
    }

    int rightPoint;

}