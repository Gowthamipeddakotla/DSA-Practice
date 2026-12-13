import java.io.*;
import java.util.*;

public class Solution {
    public static boolean checkSafeOrNot(int[][] arr,int row,int col){
        int n=arr.length;
        int m=arr[0].length;
        for(int j=col-1;j>=0;j--){
            if(arr[row][j]==1){
                return false;
            }
        }
        for(int j=col+1;j<m;j++){
            if(arr[row][j]==1){
                return false;
            }
        }
        for(int i=row-1;i>=0;i--){
            if(arr[i][col]==1){
                return false; 
            }
        }
        for(int i=row+1;i<n;i++){
            if(arr[i][col]==1){
                return false;
            }
        }
        for(int i=row-1,j=col-1;i>=0&&j>=0;i--,j--){
            if(arr[i][j]==1){
                return false;
            }
        }
        for(int i=row-1,j=col+1;i>=0&&j<m;i--,j++){
            if(arr[i][j]==1){
                return false;
            }
        }
        for(int i=row+1,j=col-1;i<n&&j>=0;i++,j--){
            if(arr[i][j]==1){
                return false;
            }
        }
        for(int i=row+1,j=col+1;i<n&&j<m;i++,j++){
            if(arr[i][j]==1){
                return false;
            }
        }
        
        return true;
    }
    public static String NQueensCheck(int[][] arr,int n,int m){
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(arr[i][j]==1){
                    boolean isSafe=checkSafeOrNot(arr,i,j);
                    if(isSafe==false){
                       return "Danger"; 
                    }
                }
                    
            }
        }
        
        
       return "N Queens";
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
        System.out.println(NQueensCheck(arr,n,n));
    }
}
