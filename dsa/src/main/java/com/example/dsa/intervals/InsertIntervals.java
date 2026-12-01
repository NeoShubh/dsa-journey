package com.example.dsa.intervals;

import java.util.ArrayList;
import java.util.List;

public class InsertIntervals {
    public static void main(String args[]) {
        int[][] intervals = new int[][]{{1, 3}, {6, 9}};
        int[] newInterval = new int[]{2, 5};

        List<int[]> lst = new ArrayList<>();
        int i=0,n=intervals.length;

        while(i<n && intervals[i][1]<newInterval[0]){
            lst.add(intervals[i]);
            i++;
        }

        while(i<n && intervals[i][1]>=newInterval[0] && intervals[i][0]<=newInterval[1] ){
            newInterval[0]=Math.min(newInterval[0],intervals[i][0]);
            newInterval[1]=Math.max(newInterval[1],intervals[i][1]);
            i++;
        }
        lst.add(newInterval);
        while(i<n ){
            lst.add(intervals[i]);
            i++;
        }

        System.out.println(lst);




    }
}
