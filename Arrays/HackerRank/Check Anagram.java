import java.io.*;
import java.util.*;

public class Solution {
    public static String checkAnagram(String str1,String str2){
        int n=str1.length();
        int m=str2.length();
        int[] freq=new int[26];
        if(n!=m){
            return "False";
        }
        for(int i=0;i<n;i++){
            char ch=str1.charAt(i);
            int index=ch-'a';
            freq[index]++;
        }
        for(int i=0;i<m;i++){
            char ch=str2.charAt(i);
            int index=ch-'a';
            freq[index]--;
        }
        for(int i=0;i<26;i++){
            if(freq[i]!=0){
               return "False"; 
            }
        }
        return "True"; 
    }

    public static void main(String[] args) {
        Scanner scn=new Scanner(System.in);
        String str1=scn.nextLine();
        String str2=scn.nextLine();
        System.out.println(checkAnagram(str1,str2));
    }
}
