package com.example.dsa.mathandGeometry;

public class MulitplyStrings {
    public static void main(String[] args) {
        String num1 = "36";
        String num2 = "0";
        if (num2.equals("0") || num1.equals("0")) {
            System.out.println("0");
        }
        int totalLength = num1.length() + num2.length();
        int arr[] = new int[totalLength];
        for (int j = num2.length() - 1; j >= 0; j--) {
            for (int i = num1.length() - 1; i >= 0; i--) {
                int c = num1.charAt(i) - '0';
                int d = num2.charAt(j) - '0';

                int mult = c * d;
                System.out.println(mult + " " + i + " " + j);
                int pos = i + j + 1;

                int sum = mult + arr[pos];

                arr[pos] = sum % 10;
                arr[pos - 1] += sum / 10;
                mult /= 10;

            }

        }

        String ans = "";
        for (int i = 0; i < arr.length; i++) {
            if (i == 0 && arr[i] == 0) {

            } else {
                ans += arr[i];
            }
        }
        System.out.println(ans);
    }


}
