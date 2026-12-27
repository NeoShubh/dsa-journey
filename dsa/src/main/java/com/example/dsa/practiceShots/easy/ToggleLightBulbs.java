package com.example.dsa.practiceShots.easy;

import java.util.*;

public class ToggleLightBulbs {
    public static void main(String[] args) {
        int[] bulbs = {10, 30, 20, 10};
        HashMap<Integer,Integer> mp = new HashMap<>();

        for(int i=0;i<bulbs.length;i++){
            mp.put(bulbs[i],mp.getOrDefault(bulbs[i], 0)+1);
        }
        List<Integer> lst = new ArrayList<>();
        for(Map.Entry<Integer,Integer> pair : mp.entrySet()){
            if(pair.getValue()==1){
                lst.add(pair.getKey());
            }
        }
        lst.stream().sorted();
        System.out.println(lst);
    }
}
