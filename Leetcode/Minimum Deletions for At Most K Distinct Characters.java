//Leetcode 3545
class Solution {
    public int findMinimunFrequencyCharater(int[] freq){
        int min = Integer.MAX_VALUE;
        int index=-1;

        for(int i = 0; i < 26; i++){
            if(freq[i] > 0 && freq[i] < min){
               min = freq[i];
               index=i;
            }
        }
        return index;
    }
    public int minDeletion(String s, int k) {
        int ans=0;
        int[] freq=new int[26];
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            freq[ch-'a']++;
        }
        int count=0;
        for(int i=0;i<26;i++){
            if(freq[i]>0){
                count++;
            }
        }
        if(count<=k){
            return 0;
        }
        else{
         while(count>k){
            int index=findMinimunFrequencyCharater(freq);
            while(freq[index]>0){
               freq[index]--;
               ans++;
            }
            count--;
         }  
        }   
       return ans; 
    }
}
