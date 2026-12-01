package com.example.dsa.intervals;

import java.util.Arrays;
import java.util.Comparator;

public class MeetingRooms {
    public static void main(String[] args) {
//        int[][]arr = {{1,4},{7,10},{10,15}};
        int[][] arr = {{2,4},{9,12},{6,10}};
        int[][]intervals = Arrays.stream(arr).sorted(Comparator.comparing(a->a[0])).toArray(int[][]::new);
        int prevEnd = intervals[0][1];
        for(int i=1;i<intervals.length;i++){
            if(prevEnd>intervals[i][0]){
                System.out.println(false);
                break;
            }
            prevEnd=intervals[i][1];
        }
        System.out.println(true);
    }
}
