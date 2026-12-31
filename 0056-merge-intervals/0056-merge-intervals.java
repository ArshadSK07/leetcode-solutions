class Solution {
    public int[][] merge(int[][] intervals) {
        ArrayList<int []> ans = new ArrayList<>();
        if(intervals.length == 0) return intervals;
        Arrays.sort(intervals,(a,b) -> a[0]-b[0]);
        int [] temp=intervals[0];
        for(int [] arr : intervals){
            if(arr[0] <= temp[1]){
                temp[1]=Math.max(temp[1],arr[1]);
            }else{
                ans.add(temp);
                temp=arr;
            }
        }
        ans.add(temp);
        int res[][] = new int[ans.size()][2];
        int i=0;
        for(int [] arr :ans){
            res[i++]=arr;
        }
        return res;
    }
}