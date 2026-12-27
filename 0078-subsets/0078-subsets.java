class Solution {
    
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList();
        int subset=1<<nums.length;
        for(int num=0;num<subset;num++){
            List<Integer> li= new ArrayList<>();
            for(int i=0;i<nums.length;i++){
                if((num&(1<<i))>0)
                    li.add(nums[i]);
            }
            ans.add(li);
        }
        return ans;
    }
}