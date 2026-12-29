package com.example.dsa.practiceShots.medium;

public class MinimumLightstoIlluminateaRoad {
    public static void main(String[] args) {

        int lights[] = {0,0,0,2,0,0,0,0,0,1,0,0};
        int n = lights.length;
        int mostRight = -1;
        int totalBulbs = 0;

        for (int i = 0; i < n; i++) {
            if (lights[i] == 0) {
                continue;
            }

            int start = Math.max(0, i - lights[i]);
            int end = Math.min(n - 1, i + lights[i]);

            if (mostRight == -1) {
                totalBulbs += (int) Math.ceil(start / 3.0);
                mostRight = end;
            } else if (start > mostRight + 1) {
                int gap = start - mostRight - 1;
                totalBulbs += (int) Math.ceil(gap / 3.0);
                mostRight = end;
            } else {
                mostRight = Math.max(mostRight, end);
            }
        }

        // Unilluminated positions at the end
        if (mostRight < n - 1) {
            int gap = n - 1 - mostRight;
            totalBulbs += (int) Math.ceil(gap / 3.0);
        }

        System.out.println(totalBulbs);

    }
}
