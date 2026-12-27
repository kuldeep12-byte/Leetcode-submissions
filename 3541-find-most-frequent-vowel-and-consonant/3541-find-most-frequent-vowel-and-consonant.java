class Solution {
    public int maxFreqSum(String s) {
        int freq[]=new int[26];
        for (int i=0;i<s.length(); i++){
            char currchar=s.charAt(i);
            freq[currchar-'a']++;
        }
        int MaxVowelfreq=0;
        int MaxConsofreq=0;
        char ans='a';

        for(int i=0;i<26;i++){
            char ch=(char)(i+'a');
            if(ch=='a' ||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
                MaxVowelfreq=Math.max(MaxVowelfreq,freq[i]);

            }else{
                MaxConsofreq=Math.max(MaxConsofreq,freq[i]);            }
        }
            
            
        
        return MaxVowelfreq + MaxConsofreq;

    }}
    
