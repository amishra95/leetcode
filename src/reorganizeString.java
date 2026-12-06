class Solution {
    public String reorganizeString(String s) {
        int[] freq = new int[26];
        
        for(int i = 0; i < s.length(); i++){
            char c = s.charAt(i);
            freq[c - 'a']++;
        }
        int maxIdx = 0;
        for(int i = 1; i < 26; i++){
            if(freq[i] >freq[maxIdx]) maxIdx = i;
        }
         if(freq[maxIdx] > (s.length()+1)/2){
            return "";
         }  

         char[] arr = new char[s.length()];
         int pos = 0;
         while(freq[maxIdx] > 0){
           arr[pos] = (char)(maxIdx + 'a');
            pos +=2;
            freq[maxIdx]--;
         }
         for(int i = 0; i < 26; i++){
            while(freq[i] > 0){
                if(pos >= s.length()){
                    pos = 1;
                }
                arr[pos] = (char)(i + 'a');
                pos+= 2;
                freq[i]--;
            }
         }

         return new String(arr);
        
    }
}
