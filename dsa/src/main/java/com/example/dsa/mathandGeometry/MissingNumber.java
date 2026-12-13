package com.example.dsa.mathandGeometry;

public class MissingNumber {
    public static void main(String[] args) {
        int[] nums = new int[]{3, 0, 1};
        int res = nums.length;
        for (int i = 0; i < nums.length; i++) {
            res += (i - nums[i]);
        }
//        for (int i = 0; i < nums.length; i++) {
//            res ^= i;
//            res ^= nums[i];
//        }

        System.out.println(res);

    }
}
