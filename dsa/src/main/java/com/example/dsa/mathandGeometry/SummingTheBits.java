package com.example.dsa.mathandGeometry;

public class SummingTheBits {
    public static void main(String [] args){
        int a= 15,b=-1;


        int sum=0;
        int carry=0;

        do{
            sum=a^b;
            carry=a&b;
            carry<<=1;
            a=sum;
            b=carry;
        }while (carry!=0);
        System.out.println(sum);


    }
}
