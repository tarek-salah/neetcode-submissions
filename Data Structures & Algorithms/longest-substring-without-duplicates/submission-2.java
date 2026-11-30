class Solution {
    public int lengthOfLongestSubstring(String s) {
        int start = 0;
        int end = 0;
        HashSet dub = new HashSet();
        int maxLen = 0;
        while(end < s.length()){
            if(!dub.contains(s.charAt(end))){
                dub.add(s.charAt(end));
                end++;
            }else{
                maxLen = Math.max(maxLen,dub.size());
                dub.remove(s.charAt(start));
                start++;
            }
        }
        return Math.max(maxLen,dub.size());
    }
}
