
// [-3, -2, 0]
// 0 max(nums[i]*dp[i-1], nums[i]) 0
class Solution {
    public int maxProduct(int[] nums) {
        int len = nums.length;
        if(len==0){
            return 0;
        }
        int[] dpMax = new int[len];
        int[] dpMin = new int[len];
        dpMax[0] = nums[0];
        dpMin[0] = nums[0];
        int ans = nums[0];
        for(int i = 1;i<len;i++){
            dpMax[i] = Math.max(nums[i], Math.max(nums[i]*dpMax[i-1], nums[i]*dpMin[i-1]));
            dpMin[i] = Math.min(nums[i], Math.min(nums[i]*dpMax[i-1], nums[i]*dpMin[i-1]));
            ans = Math.max(ans, dpMax[i]);
        }
        return ans;
    }
}
