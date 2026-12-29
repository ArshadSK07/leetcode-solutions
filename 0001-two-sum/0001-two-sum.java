class Solution {
    // static HashMap<Integer,Integer> mp=new HashMap();
    public static void ts(int [] arr,int idx , int target,int [] res,HashMap<Integer,Integer> mp){
        if(idx == arr.length) return;
        if(mp.containsKey(target-arr[idx])){
            res[0]=mp.get(target-arr[idx]);
            res[1]=idx;
            return;
        }
        mp.put(arr[idx],idx);
        ts(arr,idx+1,target,res,mp);

    }

    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> mp =new HashMap();  
        int[] res=new int[2];
        res[0]=-1;
        res[1]=-1;
        ts(nums,0,target,res,mp);
        return res;
    }
}