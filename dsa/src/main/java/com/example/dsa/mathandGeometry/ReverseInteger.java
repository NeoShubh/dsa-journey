package com.example.dsa.mathandGeometry;

public class ReverseInteger {
    public static void main(String[] args) {
        int x= -2147483412;
//        1534236469

        int ans=0;
        while (x != 0) {
            if (ans > Integer.MAX_VALUE/10 || ans == Integer.MAX_VALUE/10 && x % 10 > 7) {
                return ;
            }
            if (ans < Integer.MIN_VALUE/10 || ans == Integer.MIN_VALUE/10 && x % 10 < -8) {
                return ;
            }
            ans = x % 10 + ans *10;


            x /= 10;
        }
        System.out.println(ans);
    }
}
