class Solution {
    public String longestPalindrome(String s) {
        int len = s.length();
        if (len < 2) {
            return s;
        }
        int ans = 0;
        String str = "";
        for(int i = 0;i<len;i++){
            int[] len1 = expandAroundCenter(s, i, i);
            int[] len2 = expandAroundCenter(s, i, i + 1);
            int[] currentMax = len1[0] > len2[0] ? len1 : len2;

            if(currentMax[0] > ans){
                ans = currentMax[0];
                str = s.substring(currentMax[1], currentMax[2]);
            }
        }
        return str;
    }

    private int[] expandAroundCenter(String s, int left, int right){
        while(left>=0&&right<s.length()&&s.charAt(left)==s.charAt(right)){
                left--;
                right++;
            }
            return new int[] {right - left - 1, left + 1, right};
    }
}
