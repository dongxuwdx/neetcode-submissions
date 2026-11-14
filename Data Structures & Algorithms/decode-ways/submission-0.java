class Solution {
    public int numDecodings(String s) {
        if(s==null || s.length()==0 || s.charAt(0)=='0'){
            return 0;
        }
        int len = s.length();
        int[] dp = new int[len+1];
        dp[0] = 1;
        dp[1] = s.charAt(0)=='0' ? 0 : 1;
        for(int i = 2;i<=len;i++){
           int oneDigit = s.charAt(i - 1) - '0';
           if(oneDigit >= 1 && oneDigit<=9){
                dp[i]+=dp[i-1];
           }

           int twoDigits = Integer.parseInt(s.substring(i - 2, i));
           if(twoDigits >= 10 && twoDigits<=26){
                dp[i]+=dp[i-2];
           }
        }

        return dp[len];
    }
}
