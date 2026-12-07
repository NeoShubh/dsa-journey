package com.example.dsa.mathandGeometry;

public class PlusOne {
    public static void main(String[] args) {
//        int[] digits = new int[]{8, 9, 9, 9};
//        int[] digits = new int[]{9, 9, 9, 9};
        int[] digits = new int[]{9, 8, 9};
        int n = digits.length - 1;
        if (digits[n] < 9) {
            digits[n] += 1;
        }
        int carry = 1;
        while (n > 0) {
            System.out.println("before digits[n] " + digits[n]);
            if (digits[n] + carry > 9) {
                carry = 1;
                digits[n] = 0;
            } else {
                System.out.println("are we in "+digits[n]);

                digits[n] += carry;carry = 0;
            }
            System.out.println("after digits[n] " + digits[n]);
            n--;
        }

        System.out.println(carry);
        System.out.println(digits[0]);
        int arr[] = new int[digits.length + 1];
        if (carry != 0) {
            if (digits[0] + carry <= 9) {
                digits[0] += carry;
//                return digits;
            } else {
                digits[0] = 0;
                for (int i = 0; i < digits.length; i++) {
                    arr[i + 1] = digits[i];
                }
                arr[0] = carry;
//                return arr;
            }
        }

        for(int i=0;i<digits.length;i++){
            System.out.print(digits[i]+" ");
        }
//        for (int i = 0; i < arr.length; i++) {
//            System.out.print(arr[i] + " ");
//        }
    }
}
