import java.io.*;
import java.util.*;

public class Solution {
    public static void printSpriral(int[][] arr){
        int n=arr.length;
        int m=arr[0].length;
        int rmin=0;
        int rmax=n-1;
        int cmin=0;
        int cmax=m-1;
        int count=0;
        while(count<n*m){
            for(int r=rmin;r<=rmax&&count<m*n;r++){
                System.out.println(arr[r][cmin]);
                count++;
            }
            cmin++;
            for(int c=cmin;c<=cmax&&count<m*n;c++){
                System.out.println(arr[rmax][c]);
                count++;
            }
            rmax--;
            for(int r=rmax;r>=rmin&&count<m*n;r--){
                System.out.println(arr[r][cmax]);
                count++;
            }
            cmax--;
            for(int c=cmax;c>=cmin&&count<m*n;c--){
                System.out.println(arr[rmin][c]);
                count++;
            }
            rmin++;
        }
    }

    public static void main(String[] args) {
        Scanner scn=new Scanner(System.in);
        int n=scn.nextInt();
        int m=scn.nextInt();
        int arr[][]=new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                arr[i][j]=scn.nextInt();
            }
        }
        printSpriral(arr);
    }
}
