package com.example.dsa.mathandGeometry;

public class ReverseBit {
    public static void main(String [] args){
        int n = 5;
        int ans=0;
        for(int i=0;i<32;i++){
            int bit = n & 1;
            ans = ans << 1;
            ans = ans | bit;
            n = n >>> 1;
        }
        System.out.println(ans);
    }
}
