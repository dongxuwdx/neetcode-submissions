class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int m = nums2.length;
        if(n>m){
            return findMedianSortedArrays(nums2, nums1);
        }

        int left = 0;
        int right = n;
        int half = (n + m + 1)/2;
        while(left<=right){
            int i = (left + right)/2;
            int j = half - i;

            int maxLeftA = (i==0)?Integer.MIN_VALUE:nums1[i-1];
            int minRightA = (i==n)?Integer.MAX_VALUE:nums1[i];
            int maxLeftB = (j==0)?Integer.MIN_VALUE:nums2[j-1];
            int minRightB = (j==m)?Integer.MAX_VALUE:nums2[j];
            if(maxLeftA<=minRightB&&maxLeftB<=minRightA){
                if((n + m)%2==1){
                    return Math.max(maxLeftA, maxLeftB);
                }else{
                    return (Math.max(maxLeftA, maxLeftB) + Math.min(minRightA, minRightB))/2.0;
                }
            }else if(maxLeftA>minRightB){
                right = i - 1;
            }else{
                left = i + 1;
            }
        }

        return -1;
    }
}
