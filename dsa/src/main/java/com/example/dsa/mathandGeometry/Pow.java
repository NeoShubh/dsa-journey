package com.example.dsa.mathandGeometry;

public class Pow {
    public static void main(String[] args) {
        double x = 2.00000;
        int a = -2147483648;
        Pow p = new Pow();
        long n = a;
        if (x == 1) {
            System.out.println(1);
            return;
        }
        if (x == -1) {
            if (n % 2 == 0) {
                System.out.println(1);
                return;
            } else {
                System.out.println(-1);
                return;
            }
        }
        double ans = 1;
        if (n > 0) {
            ans = p.helper(x, n);
        } else if (n < 0) {
            n *= -1;
            ans = p.helper(x, n);

            ans = 1 / ans;
        }
        System.out.println(ans);
    }

    double helper(double x, long n) {
        double ans = 1;

        while (n > 0) {
            if (n % 2 == 1) {
                ans *= x;
            }

            x *= x;
            n /= 2;
        }

        return ans;
    }
}
