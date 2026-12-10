package com.example.dsa.mathandGeometry;

public class NumberOfOneBit {
    public static void main(String[] args) {
        int n = 11;

        int ans = 0;
        while (n > 0) {
            ans += n % 2;
            n = n >> 1;
        }
        System.out.println(ans);
    }
}
