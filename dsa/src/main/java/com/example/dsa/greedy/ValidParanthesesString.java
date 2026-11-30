package com.example.dsa.greedy;

public class ValidParanthesesString {
    public static void main(String[] args) {
        String s = "))((";

        int leftMin = 0;
        int leftMax = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == ')') {
                leftMax--;
                leftMin--;
            }
            if (s.charAt(i) == '(') {
                leftMin++;
                leftMax++;
            }
            if (s.charAt(i) == '*') {
                leftMax++;
                leftMin--;
            }
            if (leftMin < 0)
                leftMin = 0;
            if (leftMax < 0) {
                System.out.println("False");
                break;
            }

        }
        if (leftMin == 0) System.out.println("True");
        else System.out.println("False");
    }
}
