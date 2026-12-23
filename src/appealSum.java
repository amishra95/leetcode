class Solution {
    public long appealSum(String s) {
        
        long count = 0;
        HashMap<Character, Integer> map = new HashMap<>();

        char[] arr = s.toCharArray();

    for(int i = 0; i < arr.length; i++){
        int prev = map.getOrDefault(arr[i], -1);
        count += (long) (i-prev) * (arr.length-i );
        map.put(arr[i], i);


    }
        return count;

    }
}
