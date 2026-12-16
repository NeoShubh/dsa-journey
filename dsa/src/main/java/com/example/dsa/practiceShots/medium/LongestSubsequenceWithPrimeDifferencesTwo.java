package com.example.dsa.practiceShots.medium;

import java.util.Arrays;

public class LongestSubsequenceWithPrimeDifferencesTwo {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 4, 6, 10};
        LongestSubsequenceWithPrimeDifferencesTwo obj = new LongestSubsequenceWithPrimeDifferencesTwo();
        int[] dp = new int[nums.length];
        int maxDiff = 0;

        for (int num : nums) {
            maxDiff = Math.max(maxDiff, num);
        }

        boolean[] isPrime = new boolean[maxDiff + 1];
        Arrays.fill(isPrime, true);

        isPrime[0] = false;
        if (maxDiff >= 1) isPrime[1] = false;
        for (int p = 2; p * p <= maxDiff; p++) {
            if (isPrime[p]) {
                for (int k = p * p; k <= maxDiff; k += p) {
                    isPrime[k] = false;
                }
            }
        }
        int maxLen = 1;
        Arrays.fill(dp, 1);
        for (int i = 0; i < nums.length; i++) {
            for (int j = 0; j <= i - 1; j++) {
                if (isPrime[Math.abs(nums[i] - nums[j])]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                    maxLen = Math.max(maxLen, dp[i]);
                }
            }
        }
        System.out.println(maxLen);
    }

    boolean isPrime(int n) {
        if (n <= 1)
            return false;

        // Check divisibility from 2 to n-1
        for (int i = 2; i < n; i++)
            if (n % i == 0)
                return false;

        return true;
    }
}
