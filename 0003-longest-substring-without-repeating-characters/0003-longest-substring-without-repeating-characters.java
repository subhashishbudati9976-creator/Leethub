class Solution {
    public int lengthOfLongestSubstring(String s) {
        int strlen = s.length();
        int maxlen = 0;

        Map<Character, Integer> map = new HashMap<>();

        for(int i=0,j=0;j<strlen;j++){
            if(map.containsKey(s.charAt(j))){
                i = Math.max(map.get(s.charAt(j)),i);
            }
            maxlen=Math.max(maxlen,j-i+1);
            map.put(s.charAt(j),j+1);
        }
        return maxlen;
    }
}
//Very hard please check and practise again and again please this question has so much attitude such a fuckass question