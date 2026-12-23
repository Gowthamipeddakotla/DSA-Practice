import java.io.*;
import java.util.*;

public class Solution {
    public static int gcd(int n,int m){
        if(m==0){
            return n;
        }
        return gcd(m,n%m);
    }
    public static int findInverseModulo(int n,int m){
        if(m<1){
            return -1;
        }
        if(gcd(n,m)!=1){
            return -1;
        }
        for(int i=1;i<m;i++){
            if((n*i)%m==1){
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
         Scanner scn=new Scanner(System.in);
         int n=scn.nextInt();
         int m=scn.nextInt();
         System.out.println(findInverseModulo(n,m));
    }
}
