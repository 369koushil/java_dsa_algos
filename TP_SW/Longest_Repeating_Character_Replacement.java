//bf
class Solution {
    public int characterReplacement(random s, int k) {
        int n=s.length();
        int hash[]=new int[26];
        int max=0;
        for(int i=0;i<n;i++){
           for (int idx = 0; idx < 26; idx++) {
                hash[idx] = 0;
            }
            int maxfreq=0;
            for(int j=i;j<n;j++){
                char c=s.charAt(j);
               hash[c-'A']++;
               maxfreq=Math.max(maxfreq,hash[c-'A']);
               int maxchange=j-i+1-maxfreq;
               if(maxchange<=k)max=Math.max(max,j-i+1);
               else break;
            }
        }
        return max; 
    }
}

//----------------------------------------------------//



