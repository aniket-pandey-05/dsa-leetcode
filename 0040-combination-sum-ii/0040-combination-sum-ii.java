class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        Arrays.sort(candidates);
        combination(candidates,0,list,target,ans);
        return ans;
    }
    public void combination(int[] candidates,int index,List<Integer> list,int target, List<List<Integer>> ans){
        if(target == 0){
            ans.add(new ArrayList<>(list));
            return;
        }
        for (int i = index; i < candidates.length; i++) {
            if(i>index && candidates[i] == candidates[i-1]) continue;

            if(candidates[i] > target) {
                return;
            }

            list.add(candidates[i]);
            combination(candidates,i+1,list,target-candidates[i],ans);
            list.remove(list.size()-1);
        }
    }
}