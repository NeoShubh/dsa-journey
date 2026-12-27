package com.example.dsa.practiceShots.easy;

import java.util.HashMap;
import java.util.Map;

public class TotalCharacterScore {
    public static void main(String [] args){
        String word = "aabbc";
        String chars = "abc";
        int[] limits = new int[]{2, 1, 3};

        HashMap<Character,Integer> mp1 = new HashMap<>();
        HashMap<Character,Integer> mp2 = new HashMap<>();

        for(int i=0;i<word.length();i++){
            mp1.put(word.charAt(i),mp1.getOrDefault(word.charAt(i),0)+1);
        }
        for(int i=0;i<chars.length();i++){
            mp2.put(chars.charAt(i),limits[i]);
        }
        int ans =0;

        for(Map.Entry<Character,Integer> pair : mp2.entrySet()){
            if(mp1.containsKey(pair.getKey())){
                ans+= Math.min(mp1.get(pair.getKey()), pair.getValue());
            }
        }
        System.out.println(ans);
    }
}
