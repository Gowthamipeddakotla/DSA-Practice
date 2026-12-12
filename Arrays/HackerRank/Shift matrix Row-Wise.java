import java.io.*;
import java.util.*;

public class Solution {
    public static void printAns(int[][] ans){
        int n=ans.length;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print(ans[i][j]+" ");
            }
            System.out.println();
        }
        
    }
    public static void reverse(int[][] arr,int start,int end){
        int n=arr.length;
                while(start<=end){
                    for(int i=0;i<n;i++){
                       int temp=arr[i][start];
                       arr[i][start]=arr[i][end];
                       arr[i][end]=temp;
                    }
                    start++;
                    end--;
                }
        }
    public static int[][] ShiftMatrixRowWise(int[][] arr,int k){
        int n=arr.length;
        k=k-1;
            reverse(arr,0,n-1);
            reverse(arr,0,k-1);
            reverse(arr,k,n-1);
       return arr;  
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
        int k=scn.nextInt();
        int[][] ans=ShiftMatrixRowWise(arr,k);
        printAns(ans);
    }
}
