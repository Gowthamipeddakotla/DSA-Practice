import java.io.*;
import java.util.*;

public class Solution {
    public static void printResult(int[][] mat,boolean[] row,boolean[] col){
        int n=mat.length;
        int m=mat[0].length;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(row[i]||col[j]){
                    mat[i][j]=1;
                }
            }
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                System.out.print(mat[i][j]+" ");
            }
            System.out.println();
        }        
        
    }
    public static void modifyTheMatrix(int[][] mat){
        int n=mat.length;
        int m=mat[0].length;
        boolean[] row=new boolean[n];
        boolean[] col=new boolean[m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(mat[i][j]==1){
                    row[i]=true;
                    col[j]=true;
                }
            }
        }
        printResult(mat,row,col);
    }

    public static void main(String[] args) {
        Scanner scn=new Scanner(System.in);
        int m=scn.nextInt();
        int n=scn.nextInt();
        int mat[][]=new int[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                mat[i][j]=scn.nextInt();
            }
        }
        modifyTheMatrix(mat);
    }
}
