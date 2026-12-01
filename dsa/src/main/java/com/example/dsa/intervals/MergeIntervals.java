package com.example.dsa.intervals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class MergeIntervals {
    public static void main(String[] args) {
        int[][] arr = new int[][]{{1, 3}, {2, 6}, {8, 10}, {15, 18}, {0, 2}};
        int[][] intervals = Arrays.stream(arr).sorted(Comparator.comparingInt(a -> a[0])).toArray(int[][]::new);
//        for (int i = 0; i < intervals.length; i++) {
//            System.out.println(intervals[i][0] + " " + intervals[i][1]);
//        }
        List<int[]> lst = new ArrayList<>();
        int i = 0, n = arr.length;
        while (i < n) {
            int newInterval[] = {intervals[i][0], intervals[i][1]};
            while (i < n && intervals[i][1] >= newInterval[0] && intervals[i][0] <= newInterval[1]) {
                newInterval[0] = Math.min(newInterval[0], intervals[i][0]);
                newInterval[1] = Math.max(newInterval[1], intervals[i][1]);
                i++;
            }
            lst.add(newInterval);
        }
        for (int j = 0; j < lst.size(); j++) {
            System.out.println(lst.get(j)[0] + " " + lst.get(j)[1]);
        }
    }
}
