import java.io.*;
import java.util.*;

public class Solution {
    public static void multiplyMatrix(int[][] arr1,int[][] arr2){
        int n1=arr1.length;
        int m1=arr1[0].length;
        int n2=arr2.length;
        int m2=arr2[0].length;
        int ans[][]=new int[n1][m2];
        if(n2!=m1){
            System.out.println("Invalid input");
            return;
        }
        
        for(int i=0;i<n1;i++){
            for(int j=0;j<m1;j++){
                for(int k=0;k<m2;k++){
                    ans[i][k]+=arr1[i][j]*arr2[j][k];
                }
            }
        }
        for(int i=0;i<n1;i++){
            for(int j=0;j<m2;j++){
                System.out.print(ans[i][j]+" ");
            }
            System.out.println();
        }
        
    }

    public static void main(String[] args) {
        Scanner scn=new Scanner(System.in);
        int n1=scn.nextInt();
        int m1=scn.nextInt();
        int[][] arr1=new int[n1][m1];
        for(int i=0;i<n1;i++){
            for(int j=0;j<m1;j++){
                arr1[i][j]=scn.nextInt();
            }
        }
        int n2=scn.nextInt();
        int m2=scn.nextInt();
        int[][] arr2=new int[n2][m2];
        for(int i=0;i<n2;i++){
            for(int j=0;j<m2;j++){
                arr2[i][j]=scn.nextInt();
            }
        }   
        multiplyMatrix(arr1,arr2);
    }
}
