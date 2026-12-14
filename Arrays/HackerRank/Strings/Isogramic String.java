import java.io.*;
import java.util.*;

public class Solution {
    public static String checkIsogram(String s){
        int n=s.length();
        char[] ch=new char[26];
        for(int i=0;i<n;i++){
            char c=s.charAt(i);
            int index=(c-'a')-0;
            ch[index]++;
        }
        for(int i=0;i<26;i++){
            if(ch[i]>1){
                return "Not an Isogram";
            }
        }
        return "Isogram";
    }

    public static void main(String[] args) {
        Scanner scn=new Scanner(System.in);
        String s=scn.nextLine();
        System.out.println(checkIsogram(s));
    }
}
