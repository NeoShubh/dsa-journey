package com.example.dsa.companaylevelDSA.metlife;

public class NumberOfWordInString {
    public static void main(String [] args){
        String s = "abc def";
        int count =0;
        for(int i=0;i<s.length();i++){

            if (s.charAt(i) != ' ' &&
                    (i == 0 || s.charAt(i - 1) == ' ')) {
                count++;
            }
        }
        System.out.println(count);
    }
}
