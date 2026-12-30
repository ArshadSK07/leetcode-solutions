class Solution {
    public static void fun(List<Integer> list, int k, List<List<Integer>> ans,int n){
        if(list.size() == k){
            // Collections.sort(list);
            ans.add(new ArrayList(list));
            return;
        }
        int  i;
        if(list.isEmpty() == false )
            i=list.get(list.size()-1);
        else
            i=1;
        
        for(;i<=n;i++){
            if(list.isEmpty() == false &&  list.contains(i))
                continue;
            list.add(i);
            fun(list,k,ans,n);
            list.remove(list.size()-1);
        }
    }
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> ans = new ArrayList();
        List<Integer> list= new ArrayList();
        fun(list,k,ans,n);
        // List<List<Integer>> res= new ArrayList();
        // for(List<Integer> li : ans){
        //     res.add(new ArrayList(li));
        // }
        // return res;
        return ans;
    }
}