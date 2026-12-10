class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> list = new ArrayList<>();
        List<Integer> l = new ArrayList<>();
        backtrack(list, l,nums, 0);
        return list;      
    }

    public void backtrack(List<List<Integer>> list, List<Integer> l,  int[] nums, int i){
       if(i == nums.length){
        list.add(new ArrayList<>(l));
        return;
       }

    l.add(nums[i]);
    backtrack(list, l, nums, i+1);
    l.remove(l.size()-1);

    backtrack(list, l, nums, i+1);

    }
}
