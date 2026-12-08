import java.io.*;
import java.util.*;

public class Solution {
    public static void printAns(int[] ans){
        int i=0;
        while(i<ans.length-1&&ans[i]==0){
            i++;
        }
        while(i<ans.length){
            System.out.println(ans[i]+" ");
            i++;
        }
    }
    public static void sumArrays(int[] arr1,int[] arr2,int n1,int n2){
        int sum=0;
        int carry=0;
        int rem=0;
        int n=Math.max(n1,n2)+1;
        int[] ans=new int[n];
        int i=n1-1;
        int j=n2-1;
        int k=n-1;
        while(k>=0){
            if(i>=0&&j>=0){
                sum=arr1[i]+arr2[j]+carry;
                carry=sum/10;
                rem=sum%10;
                ans[k]=rem;
                k--;
                i--;
                j--;
            }
            if(i>=0&&j<0){
                sum=arr1[i]+carry;
                carry=sum/10;
                rem=sum%10;
                ans[k]=rem;
                k--;
                i--;
            }
            if(j>=0&&i<0){
                sum=arr2[j]+carry;
                carry=sum/10;
                rem=sum%10;
                ans[k]=rem;
                k--;
                j--;
            }
            if(i<0 && j<0){
                ans[k] = carry;
                k--;
            }
            
        }
        printAns(ans);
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
        sumArrays(arr1,arr2,n1,n2);
    }
}
