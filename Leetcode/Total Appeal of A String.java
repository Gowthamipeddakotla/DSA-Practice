class Solution {
    public int findDistinctCharacters(String str){   //worked but not passed all test cases need optimisation
        int[] freq=new int[26];
        int count=0;
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            freq[ch-'a']++;
        }
        for(int i=0;i<26;i++){
            if(freq[i]>0){
                count++;
            }
        }
        return count;
    }
    public long appealSum(String s) {
        int appeal=0;
        for(int i=0;i<s.length();i++){
            for(int j=i;j<s.length();j++){
                String substr="";
                for(int k=i;k<=j;k++){
                    substr+=s.charAt(k);
                }
                appeal+=findDistinctCharacters(substr);
            }
        }
       return appeal; 
    }
}
