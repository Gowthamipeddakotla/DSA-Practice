import java.io.*;
import java.util.*;

public class Solution {
    public static boolean isPolindrome(int[][] arr,int row){
        int left=0;
        int right=arr[0].length-1;
        while(left<=right){
            if(arr[row][left]!=arr[row][right]){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
    public static int countAllPolindromicRows(int[][] arr,int n,int m){
        int count=0;
        for(int i=0;i<n;i++){
           if(isPolindrome(arr,i)){
             count++;
           } 
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner scn=new Scanner(System.in);
        int n=scn.nextInt();
        int m=scn.nextInt();
        int[][] arr=new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                arr[i][j]=scn.nextInt();
            }
        }
        System.out.println(countAllPolindromicRows(arr,n,m));
    }
}
