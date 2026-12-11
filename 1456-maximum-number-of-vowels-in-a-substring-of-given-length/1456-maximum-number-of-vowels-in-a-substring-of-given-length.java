class Solution {
    public boolean isVowel(char c){
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
    }
    public int maxVowels(String s, int k) {
        int max=0;
        int l=0;
        int v=0;
        for(int r=0;r<s.length();r++){
            if(isVowel(s.charAt(r)))  v++;
            if(r-l+1 == k){
                max=Math.max(max,v);
                if(isVowel(s.charAt(l))) v--;
                l++;
            }   
        }
        return max;
    }
}