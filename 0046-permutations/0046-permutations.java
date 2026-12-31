class Solution {
    public static void func(int [] arr , int idx , List<Integer> list, List<List<Integer>> ans,boolean [] visited){
        if(idx == arr.length){
            ans.add(new ArrayList(list));
            return;
        }
        for(int i=0;i<arr.length;i++){
            if(visited[i] == false){
                list.add(arr[i]);
                visited[i]=true;
                func(arr,idx+1,list,ans,visited);
                visited[i]=false;
                list.remove(list.size()-1);
            }
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        List<Integer> list = new ArrayList();
        List<List<Integer>> ans = new ArrayList();
        boolean [] visited = new boolean[nums.length];
        func(nums,0,list,ans,visited);
        return ans;
    }
}