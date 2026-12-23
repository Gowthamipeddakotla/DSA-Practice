import java.io.*;
import java.util.*;

public class Solution {
    public static int findExponent(int x,int n){
          if (n<0)
              return -1;
          if(n==0)
              return 1;
          if(n==1)
              return x;
          int exponent=findExponent(x,n/2);
          if(n%2!=0){
              return x*exponent*exponent;   
          }
          else{
              return exponent*exponent;
          }
    }
    public static int modularExponentiation(int x,int n,int m){
        int exponent=findExponent(x,n);
        return exponent%m;
    }
    public static void main(String[] args) {
        Scanner scn=new Scanner(System.in);
        int x=scn.nextInt();
        int n=scn.nextInt();
        int m=scn.nextInt();
        System.out.println(modularExponentiation(x,n,m));
    }
}
