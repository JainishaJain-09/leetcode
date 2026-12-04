
class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        ArrayList<List<Integer>> ans=new ArrayList<>();
        ArrayList<Integer> list=new ArrayList<>();
        solve(0,candidates,target,ans,list);
        return ans;
    }
    public void solve(int index,int[] candidates,int target,ArrayList<List<Integer>> ans,ArrayList<Integer> list) {
        if(index==candidates.length) {
            if(target==0) {
                ans.add(new ArrayList<>(list));
            }
            return;
        }
        if(candidates[index]<=target) {
            list.add(candidates[index]);
            solve(index,candidates,target-candidates[index],ans,list);
            list.remove(list.size()-1);
        }
        solve(index+1,candidates,target,ans,list);
    }
}
