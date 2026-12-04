class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        backtrack(0,nums,new ArrayList<>(),res);
        return res;
    }
    void backtrack(int index,int[] nums, List<Integer> curr, List<List<Integer>> res){
        if(index==nums.length){
            res.add(new ArrayList<>(curr));
            return;
        }
        for(int i=0;i<nums.length;i++){
            if(!curr.contains(nums[i])){
                curr.add(nums[i]);
                backtrack(index+1,nums,curr,res);
                curr.remove(curr.size()-1);

                
            }
        }
    }
}


