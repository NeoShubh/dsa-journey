package com.example.dsa.intervals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class NonOverlappingIntervals {
    public static void main(String[] args) {
        int[][] arr = new int[][]{{1, 5}, {2, 3}, {4, 6}};
        int[][] intervals = Arrays.stream(arr).sorted(Comparator.comparing(a -> a[0])).toArray(int[][]::new);
        List<int[]> lst = new ArrayList<>();
        int n = intervals.length;
        int ans=0;
        int prevEnd = intervals[0][1];
        for (int i = 1; i < n; i++) {
            if (intervals[i][0] < prevEnd) {
                ans++;
                prevEnd = Math.min(prevEnd, intervals[i][1]);
            } else {
                prevEnd = intervals[i][1];
            }
        }
        System.out.println(ans);
    }
}
