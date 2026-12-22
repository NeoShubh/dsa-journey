package com.example.dsa.companaylevelDSA.metlife;

public class ReverseWordsinaString {
    public static void main(String[] args) {
        String s = "the sky is blue";
        ReverseWordsinaString obj = new ReverseWordsinaString();
        int i = s.length() - 1;
        int j = s.length() - 1;
        String word = "";
        String finalString = "";
        while (j >= 0) {

            if (s.charAt(j) != ' ') {
                word += s.charAt(j);
            } else if (word.length() > 0) {

                finalString += obj.reverse(word) + " ";
                word = "";
            }
            j--;
        }
        if (word.length() > 0) {
            finalString += obj.reverse(word);
        }
        System.out.println(finalString.strip());
    }

    String reverse(String s) {
        String reversedStr = "";
        for (int i = s.length() - 1; i >= 0; i--) {
            reversedStr += s.charAt(i);
        }
        return reversedStr;
    }

}
