class Solution {
    public int findCenter(int[][] edges) {
        Map<Integer,Integer> mp = new HashMap();
        for(int [] arr : edges){
            mp.put(arr[0],mp.getOrDefault(arr[0],0)+1);
            mp.put(arr[1],mp.getOrDefault(arr[1],0)+1);
        }
        int max=1;
        int maxrep=0;
        for(int ele : mp.keySet()){
            if(mp.get(ele) > maxrep){
                maxrep=mp.get(ele);
                max=ele;
            }
        }
        return max;
    }
}