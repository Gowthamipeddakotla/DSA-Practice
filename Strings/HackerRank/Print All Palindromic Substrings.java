import java.io.*;
import java.util.*;

public class Solution {
    public static boolean checkPalindrome(String str,int i,int j){
        int left=i;
        int right=j;
        while(i<=j){
            if(str.charAt(i)!=str.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
 
    public static void printAllPalindromicSubstrings(String str){
        int n=str.length();
        int i=0;
        int j=0;
        for(i=0;i<n;i++){
            j=i;
            while(j<n){
                boolean flag=checkPalindrome(str,i,j);
                if(flag==true){
                    System.out.println(str.substring(i,j+1));
                }
                j++;
            }
        }
    }

    public static void main(String[] args) {
    Scanner scn=new Scanner(System.in);
    String str=scn.nextLine();
    printAllPalindromicSubstrings(str);
    }
}
