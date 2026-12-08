import java.io.*;
import java.util.*;

public class Solution {
    public static void reverseArray(String[][] arr){
        int n=arr.length;
        int m=arr[0].length;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                System.out.print(arr[j][i]+" ");
            }
            System.out.println();
        }
    }
     public static int findMax(int[] arr){
        int n=arr.length;
        int max=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        return max;
     }
     public static String[][] printBarChart(int[] arr, int max){
        int n=arr.length;
        String[][] arr2=new String[n][max];
        for(int i=0;i<n;i++){
            for(int j=0;j<max-arr[i];j++){
                arr2[i][j]=" ";
            }
            for(int j=max-arr[i];j<max;j++){
                arr2[i][j]="*";
            }
        }
        return arr2;
     }
     public static void main(String[] args) {
        Scanner scn=new Scanner(System.in);
        int n=scn.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=scn.nextInt();
        }
        int max=findMax(arr);
        String arr2[][]=printBarChart(arr,max);
        reverseArray(arr2);
    }
}
