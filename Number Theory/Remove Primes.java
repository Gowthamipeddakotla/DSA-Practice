import java.io.*;
import java.util.*;

public class Solution {
    public static boolean isPrime(int n){
        if(n==0||n==1){
            return false;
        }
        for(int i=2;i*i<=n;i++){
            if(n%i==0)
            return false;
        }
        return true;
    }
    public static ArrayList<Integer> removePrimes(ArrayList<Integer> arr){
        int n=arr.size();
        for(int i=0;i<n;i++){
            if(isPrime(arr.get(i))){
                arr.remove(i);
                n--;
                i--;
            }
        }
        return arr;
    }
    
    public static void main(String[] args) {
        Scanner scn=new Scanner(System.in);
        int n=scn.nextInt();
        ArrayList<Integer> arr=new ArrayList<>();
        for(int i=0;i<n;i++){
            int ele=scn.nextInt();
            arr.add(ele);
        }
        System.out.println(removePrimes(arr));
    }
}
