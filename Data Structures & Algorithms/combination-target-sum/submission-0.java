class Solution {

    private List<List<Integer>> ans;

    public List<List<Integer>> combinationSum(int[] nums, int target) {
        ans = new ArrayList<>();
        Arrays.sort(nums);
        dfs(0, 0, nums, target, new ArrayList<>());
        return ans;
    }

    private void dfs(int sum, int index, int[] nums, int target, List<Integer> order){
        if(sum==target){
            ans.add(new ArrayList<>(order));
            return ;
        }

        for(int i = index;i<nums.length;i++){
            if(sum + nums[i] > target){
                break ;
            }
            sum+=nums[i];
            order.add(nums[i]);
            dfs(sum, i, nums, target, order);
            order.remove(order.size()-1);
            sum-=nums[i];
        }
    }
}
