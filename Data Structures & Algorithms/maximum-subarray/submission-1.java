class Solution {
    public int maxSubArray(int[] nums) {
        int n = nums.length;
        int currentSum = 0;
        int minPrefixSum = 0;
        int maxSum = nums[0];

        for(int num: nums){
            currentSum+=num;

            maxSum = Math.max(maxSum, currentSum - minPrefixSum);

            minPrefixSum = Math.min(minPrefixSum, currentSum);
        }

        return maxSum;
    }
}
