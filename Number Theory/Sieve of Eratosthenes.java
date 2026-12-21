import java.io.*;
import java.util.*;

public class Solution {
    public static void sieveOfEratosthenes(int n){
        boolean[] arr=new boolean[n+1];
        arr[0]=true;
        arr[1]=true;
        for(int i=2;i<n+1;i++){
            arr[i]=false;
        }
        for(int i=2;i<=n;i++){
            if(arr[i]==false){
                for(int j=2*i;j<=n;j+=i){
                    arr[j]=true;
                }
            }
        }
        for(int i=2;i<n+1;i++){
            if(arr[i]==false){
                System.out.println(i);
            }
        }
    }

    public static void main(String[] args) {
        Scanner scn=new Scanner(System.in);
        int n=scn.nextInt();
        sieveOfEratosthenes(n);
    }
}
