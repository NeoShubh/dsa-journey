package com.example.dsa.mathandGeometry;

import java.util.HashSet;

public class HappyNumbers {
    public static void main(String[] args) {
        HappyNumbers hn = new HappyNumbers();
        int n = 2;
        HashSet<Integer> st = new HashSet<>();
        while (n > 0) {
           n=hn.SumOfSquares(n);
            if (n == 1) {
                System.out.println("TRUE");
                break;
            }
            if (st.contains(n)) {
                System.out.println("False");
                break;
            }
                st.add(n);
        }
    }


    int SumOfSquares(int n) {
        int sum = 0;
        while (n > 0) {
            int a = n % 10; // we get 9 from 19
            sum += a * a;
            n /= 10;
        }
        return sum;
    }
}
