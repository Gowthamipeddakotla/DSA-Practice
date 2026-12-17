import java.io.*;
import java.util.*;

public class Solution {
    public static void ToggleCase(String str){
        int n=str.length();
        String ans="";
        for(int i=0;i<n;i++){
            int index=0;
            char ch=str.charAt(i);
            if(ch>='A'&&ch<='Z'){
                index=ch-'A';
                ans+=(char)('a'+index);
            }
            if(ch>='a'&&ch<='z'){
                index=ch-'a';
                ans+=(char)('A'+index);
            }
        }
        System.out.println(ans);
    }

    public static void main(String[] args) {
        Scanner scn=new Scanner(System.in);
        String str=scn.nextLine();
        ToggleCase(str);
    }
}
