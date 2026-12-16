package com.example.dsa.practiceShots.easy;

public class LongestSubsequenceWithPrimeDifferences {
    public static void main(String [] args){
        int[] nums = new int[]{12, 5, 10, 13, 15, 6,7};
        if(nums.length%2==0){
            System.out.println(nums.length/2);
        }
        else{
            System.out.println(nums.length/2+1);
        }
    }
}
