package com.example.dsa.intervals;

import java.util.Arrays;

public class MeetingRoomsTwo {
    public static void main(String[] args) {
        int[] start = {0, 5, 10};
        int end[] = {10, 15, 30};
        start = Arrays.stream(start).sorted().toArray();
        end = Arrays.stream(end).sorted().toArray();
        int i = 0, j = 0, rooms = 0, maxRooms = 0;
        while (i < start.length && j < end.length) {
            if (start[i] < end[j]) {
                rooms++;
                i++;
            } else {
                rooms--;
                j++;
            }
            maxRooms=Math.max(rooms,maxRooms);
        }
        System.out.println(maxRooms);
    }
}
