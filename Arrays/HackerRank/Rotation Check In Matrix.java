import java.io.*;
import java.util.*;

public class Solution {
    public static String rotationCheckInMatrix(int[][] arr,int n){
        String str="";
        for(int i=0;i<n;i++){
            str+=arr[0][i];
        } 
        str+=str;
        for(int i=0;i<n;i++){
            String string="";
            for(int j=0;j<n;j++){
                string+=arr[i][j];
                if(!str.contains(string)){
                    return "NO";
                }
            }
            
        }
        return "YES";
            
    }

    public static void main(String[] args) {
        Scanner scn=new Scanner(System.in);
        int n=scn.nextInt();
        int[][] arr=new int[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
               arr[i][j]=scn.nextInt();
            }
        }
        System.out.println(rotationCheckInMatrix(arr,n));
    }
}
