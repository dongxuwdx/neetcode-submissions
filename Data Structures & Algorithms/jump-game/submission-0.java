class Solution {
    public boolean canJump(int[] nums) {
        int n = nums.length;
        int fastest = 0;
        for(int i = 0;i<n;i++){
            if(i > fastest){
                return false;
            }
            fastest = Math.max(fastest, i + nums[i]);
        }
        return true;
    }
}
