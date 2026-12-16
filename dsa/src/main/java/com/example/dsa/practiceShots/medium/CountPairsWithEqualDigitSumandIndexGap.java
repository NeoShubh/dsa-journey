package com.example.dsa.practiceShots.medium;

import java.util.HashMap;

public class CountPairsWithEqualDigitSumandIndexGap {
    public static void main(String[] args) {
//        int[] nums = new int[]{12, 21, 30, 3};
        int[] nums = new int[]{5};
        int d = 1;
        int[] digitSum = new int[nums.length];

        HashMap<Integer, Integer> mp = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int x = nums[i];
            while (x > 0) {
                digitSum[i] += x % 10;
                x /= 10;
            }
        }
        int ans = 0;

        for (int j = 0; j < nums.length; j++) {
            if (j - d >= 0) {
                mp.put(digitSum[j - d], mp.getOrDefault(digitSum[j-d], 0) + 1);
                ans +=mp.getOrDefault(digitSum[j],0);
            }
        }
        System.out.println(ans);
    }
}
