package com.example.dsa.mathandGeometry;

public class CoutingBits {
    public static void main(String[] args) {

//        Input: n = 5
//        Output: [0,1,1,2,1,2]
//        Explanation:
//        0 --> 0
//        1 --> 1
//        2 --> 10
//        3 --> 11
//        4 --> 100
//        5 --> 101

        int n=5;
        int res[] = new int[n+1];
        int offset = 1;
        for(int i=1;i<=n;i++){
            if(offset*2==i){
                offset=i;
            }
            res[i]=1 + res[i-offset];
        }
        for(int i=0;i<res.length;i++)
            System.out.print(res[i]+" ");
        int t = -3;

        System.out.println(t >> 1);
        System.out.println(t >>> 1);

    }
}
