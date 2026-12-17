package com.example.dsa.practiceShots.easy;

import java.lang.reflect.Array;
import java.util.Arrays;

public class KStepArraySimulation {
    public static void main(String[] args) {
//        int[] nums = new int[]{3, 1, 2, 4, 2};
//        int k = 1;
        int[] nums = new int[]{1, 1, 2, 2};
        int k = 2;
        int []updated = Arrays.copyOf(nums,nums.length);
        int n = nums.length;
        while(k-->0) {
            for (int i = 0; i < nums.length; i++) {
                if (i > 0 && nums[i] > nums[i - 1]) {
                    updated[i]++;
                }
                if (i < n - 1 && nums[i] <= nums[i + 1]) {
                    updated[i]--;
                }
            }
            nums= Arrays.stream(updated).toArray();
        }
        System.out.println("we are out");
        for(int i=0;i<updated.length;i++){
            System.out.print(updated[i]+" ");
        }

    }
}
