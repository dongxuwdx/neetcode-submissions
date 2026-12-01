class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] ans = new int[n-k+1];
        int index = 0;
        Deque<Integer> deque = new ArrayDeque<>();
        
        for(int right = 0;right<n;right++){
            while(!deque.isEmpty()&&nums[deque.peekLast()]<nums[right]){
                deque.pollLast();
            }
            deque.offerLast(right);
            int left = right - k + 1;
            if(deque.peekFirst()<left){
                deque.pollFirst();
            }

            if(left>=0){
                ans[index++] = nums[deque.peekFirst()];
            }
        }

        return ans;
    }
}
