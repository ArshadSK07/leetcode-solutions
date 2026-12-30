class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String , Integer> mp = new HashMap();
        for(String s : arr){
            mp.put(s,mp.getOrDefault(s,0)+1);
        }
        int cnt=0;
        for(String s:arr){
            if(mp.get(s)==1){
                cnt++;
                if(cnt == k){
                    return s;
                }
            }
        }
        return "";
        // for(String s : mp.keySet()){
        //     if(mp.get(s)>1) mp.remove(s);
        // }
        // int i=0;
        // for(String s : mp.keySet()){
        //     i++;
        //     if(i==k){
        //         return s;
        //     }
        // }
        
    }
}