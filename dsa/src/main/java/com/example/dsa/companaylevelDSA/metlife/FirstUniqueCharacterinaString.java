package com.example.dsa.companaylevelDSA.metlife;

import java.util.*;

public class FirstUniqueCharacterinaString {
    public static void main(String[] args) {
        String s = "leetcode";
        LinkedHashSet<Character> st = new LinkedHashSet<>();
        TreeMap<Character, List<Integer>> mp = new TreeMap<>();
        for (int i = 0; i < s.length(); i++) {
            st.add(s.charAt(i));
           mp.putIfAbsent(s.charAt(i),new ArrayList<>());
           mp.get(s.charAt(i)).add(i);
        }
        Iterator<Character> chitr = st.iterator();
        while(chitr.hasNext()){
            Character ch = chitr.next();
            if(mp.containsKey(ch) && mp.get(ch).size()!=1){
                chitr.remove();
            }
        }
        if (!st.isEmpty()) {
            System.out.println(mp.get(st.getFirst()).get(0));
        } else {
            System.out.println(-1);
        }
    }
}
