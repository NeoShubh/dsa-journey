package com.example.dsa.mathandGeometry;

public class SingleNumber {
    public static void main(String[] args) {
        int[] nums = new int[]{2, 2, 1};
        int res = 0;
        for (int i = 0; i < nums.length; i++) {
            res = res ^ nums[i];
        }
        System.out.println(res);
    }
}
