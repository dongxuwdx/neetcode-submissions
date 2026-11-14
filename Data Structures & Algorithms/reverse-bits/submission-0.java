class Solution {
    public int reverseBits(int n) {
        int sum = 0;
        for (int i = 0; i < 32; i++) {
            sum<<=1;
            if ((n & 1) == 1){
                sum+=1;
            }
            n>>>=1;
        }
        return sum;
    }
}
