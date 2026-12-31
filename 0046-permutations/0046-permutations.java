class Solution {
    public static void func(int [] arr , int idx ,  List<List<Integer>> ans){
        if(idx == arr.length){
            ArrayList<Integer> temp = new ArrayList();
            for(int ele : arr)
                temp.add(ele);
            ans.add(temp);
            return;
        }
        for(int i=idx;i<arr.length;i++){
            arr[i]=arr[i]+arr[idx]-(arr[idx]=arr[i]);
            func(arr,idx+1,ans);
            arr[i]=arr[i]+arr[idx]-(arr[idx]=arr[i]);
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        
        List<List<Integer>> ans = new ArrayList();
        func(nums,0,ans);
        return ans;
    }
}