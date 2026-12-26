class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans = new ArrayList();
        for(int n : bulbs){
            if(ans.contains(n)){
                ans.remove(Integer.valueOf(n));
            }else{
                ans.add(n);
            }
        }
        Collections.sort(ans);
        return ans;
    }
}