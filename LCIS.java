class Solution {
    public int findLengthOfLCIS(int[] nums) {
        int len = 1;
        int maxlen = 1;
        for(int i = 0; i < nums.length-1; i++){
            if(nums[i] < nums[i+1]){
                len++;
            }
            else{
                len = 1;
            }
        maxlen = Math.max(maxlen, len);
        }

        return maxlen;
    }
}
