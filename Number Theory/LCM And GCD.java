import java.io.*;
import java.util.*;

public class Solution {
    public static int findGCD(int a,int b){
        if(b==0){
            return a;
        }
        return findGCD(b,a%b);
    }

    public static void main(String[] args) {
        Scanner scn=new Scanner(System.in);
        int a=scn.nextInt();
        int b=scn.nextInt();
        int gcd=findGCD(a,b);
        System.out.println(gcd);
        System.out.println((a*b)/gcd);
    }
}
