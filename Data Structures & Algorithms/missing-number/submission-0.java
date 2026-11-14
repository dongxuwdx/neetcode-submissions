class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int number = 0;
        for(int i = 0;i<=n;i++){
            number^=i;
        }
        for(int i = 0;i<nums.length;i++){
            number^=nums[i];
        }
        return number;
    }
}
