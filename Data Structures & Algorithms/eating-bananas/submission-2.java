class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int right = 0;
        for(int i = 0;i<piles.length;i++){
            right = Math.max(right, piles[i]);
        }
        int left = 1;
        int ans = right;
        while(left<=right){
            int mid = left + (right-left)/2;
            long hour = check(mid, piles);
            // System.out.println(mid + " " + hour); 
            if(hour<=h){
                ans = Math.min(ans, mid);
                right = mid - 1;
            }else {
                left = mid + 1;
            }
        }
        return ans;
    }

    private long check(int num, int[] piles){
        long hour = 0;
        for(int i = 0;i<piles.length;i++){
            // System.out.println(hour + " " + piles[i] + " " + num);
            hour += piles[i] / num + (piles[i] % num == 0 ? 0 : 1);
        }
        return hour;
    }
}
