class Solution {
    public int findContentChildren(int[] g, int[] s) {
        int n = g.length;
        int m = s.length;
        Arrays.sort(g);
        Arrays.sort(s);
        int co=0;
        int ch=0;
        while(co<m){
            if(ch < n && s[co] >= g[ch])
                ch++;
            co++;
        }
        return ch;
    }
}