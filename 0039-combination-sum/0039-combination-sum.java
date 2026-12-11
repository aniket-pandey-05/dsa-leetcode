class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        comb(candidates,0,target,list,ans);
        return ans;
    }
    public void comb(int[] candidates,int n,int target,List<Integer> list,List<List<Integer>> ans){
        if (target == 0) {
            ans.add(new ArrayList<>(list));
            return;
        }
        if (n >= candidates.length || target < 0) {
            return;
        }
        list.add(candidates[n]);
        comb(candidates, n, target - candidates[n], list, ans);

        list.remove(list.size() - 1);
        
        comb(candidates, n + 1, target, list, ans);
    }
}