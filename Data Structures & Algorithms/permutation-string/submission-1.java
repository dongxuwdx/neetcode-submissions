class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int[] seen = new int[26];
        for(char ch : s1.toCharArray()){
            seen[ch-'a']+=1;
        }

        int left = 0;
        while(left<s2.length()){
            if(seen[s2.charAt(left)-'a']>0){
                int right = left;
                int[] copySeen = seen.clone();
                while(right<s2.length()&&copySeen[s2.charAt(right)-'a']>0){
                    copySeen[s2.charAt(right)-'a']--;
                    right++;
                }
                if(right-left==s1.length()){
                    return true;
                }
            }
            left++;
        }

        return false;
    }
}
