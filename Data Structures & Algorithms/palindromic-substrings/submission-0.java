// s = abc
// 3
// s = aaa
// 6
// s = abba
// 6
// ""
// 0
// null
// 0


class Solution {
    public int countSubstrings(String s) {
        if(s==null){
            return 0;
        }
        int len = s.length();
        if(s.length()<0){
            return 0;
        }
        int count = 0;
        for(int i = 0;i<len;i++){
            int countOld = countPalin(s, i, i);
            int countEven = countPalin(s, i, i + 1);
            count+=countOld + countEven;
        }
        return count;
    }

    private int countPalin(String s, int left, int right){
        int count = 0;
        while(left>=0&&right<s.length()&&s.charAt(left)==s.charAt(right)){
            left--;
            right++;
            count++;
        }
        return count;
    }
}
