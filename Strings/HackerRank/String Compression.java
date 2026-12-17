import java.io.*;
import java.util.*;

public class Solution {
    public static void StringCompression(String str){
        int n=str.length();
        String ans1="";
        String ans2="";
        int i=0;
        while(i<n){
            int count=1;
            char ch=str.charAt(i);
            ans1+=ch;
            ans2+=ch;
            while(((i<n-1)&&ch==str.charAt(i+1))){
                count++;
                i++;
            }
            if(count>1){
               ans2+=count;
            }
            i++;
        }
        System.out.println(ans1);
        System.out.println(ans2);
    }
    public static void main(String[] args) {
        Scanner scn=new Scanner(System.in);
        String str=scn.nextLine();
        StringCompression(str);
    }
}
