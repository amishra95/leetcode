class Solution {
    public int leastInterval(char[] tasks, int n) {

       
        int[] freq = new int[26];
        for(char t : tasks){
            freq[t - 'A']++;
        }

        Arrays.sort(freq);
        int maxfreq = freq[25]; // Since we have the sorted freq array, we know this is the last one
        int idle = (maxfreq - 1) * n;   
   
    for(int i = 24; i >= 0; i--){
        idle -= Math.min(freq[i], maxfreq - 1);
     }

    idle = Math.max(0, idle);
        return tasks.length + idle;




   

        
    }
}
