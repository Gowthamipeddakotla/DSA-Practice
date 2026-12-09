import java.io.*;
import java.util.*;

public class Solution {
    public static int[] findDifference(int[] arr1,int[] arr2){
        int n1=arr1.length;
        int n2=arr2.length;
        int i=n1-1;
        int j=n2-1;
        int k=n2-1;
        int borrow=0;
        int ans[]=new int[n2];
        while(k>=0){
            int digit2=(i>=0)?arr1[i]:0;
            int digit1=arr2[j];
            
            int d=digit1-borrow-digit2;
            if(d<0){
                d+=10;
                borrow=1;
            }
            else{
                borrow=0;
            }
           ans[k]=d;
           k--;
           j--;
           i--; 
        }
        return ans;
    }
    public static void printAns(int[] ans){
        int n=ans.length;
        int i;
        for(i=0;i<n;i++){
            while(i<n-1&&ans[i]==0){
                i++;
            }
            while(i<ans.length){
                System.out.println(ans[i]);
                i++;
            }
        }
    }

    public static void main(String[] args) {
        Scanner scn=new Scanner(System.in);
        int n1=scn.nextInt();
        int[] arr1=new int[n1];
        for(int i=0;i<n1;i++){
            arr1[i]=scn.nextInt();
        }
        int n2=scn.nextInt();
        int[] arr2=new int[n2];
        for(int i=0;i<n2;i++){
            arr2[i]=scn.nextInt();
        }
        int[] ans=findDifference(arr1,arr2);
        printAns(ans);
    }
}
