package com.example.dsa.mathandGeometry;

import java.util.HashMap;
import java.util.Map;

class DetectSquares {

    record Pair(int first, int second) {}

    Map<Pair, Integer> mp;

    public DetectSquares() {
        mp = new HashMap<>();
    }

    public void add(int[] point) {
        Pair p = new Pair(point[0], point[1]);
        mp.put(p, mp.getOrDefault(p, 0) + 1);
    }

    public int count(int[] point) {
        int ans = 0;

        for (Map.Entry<Pair, Integer> element : mp.entrySet()) {

            Pair p = element.getKey();

            int x = p.first();
            int y = p.second();

            if (x != point[0] &&
                    Math.abs(x - point[0]) == Math.abs(y - point[1]) &&
                    mp.containsKey(new Pair(x, point[1])) &&
                    mp.containsKey(new Pair(point[0], y))) {

                ans += mp.get(p)
                        * mp.get(new Pair(x, point[1]))
                        * mp.get(new Pair(point[0], y));
            }
        }

        return ans;
    }
    public static void main(String[] args) {
        DetectSquares obj = new DetectSquares();

        obj.add(new int[]{3, 10});
        obj.add(new int[]{11, 2});
        obj.add(new int[]{3, 2});

        System.out.println(obj.count(new int[]{11, 10})); // 1

        obj.add(new int[]{11, 2});

        System.out.println(obj.count(new int[]{11, 10})); // 2
    }
}