class Solution {
    public int rob(int[] nums) {
        if(nums.length==0){
            return 0;
        }
        if(nums.length==1){
            return nums[0];
        }
        if(nums.length==2){
            return Math.max(nums[0], nums[1]);
        }
        return Math.max(dp(0, nums.length-2, nums),
            dp(1, nums.length-1, nums));
    }

    private int dp(int start, int end, int[] nums){
        int ans = 0;
        int[] dp = new int[nums.length];
        if(start==0){
            dp[0] = nums[0];
            dp[1] = Math.max(nums[0], nums[1]);
        }else{
            dp[0] = 0;
            dp[1] = nums[1];
        }
        
        for(int i = 2;i<=end;i++){
            dp[i] = Math.max(dp[i-1], dp[i-2] + nums[i]);
            ans = Math.max(ans, dp[i]);
        }
        return ans;
    }
}
