class Solution {
    public int eraseOverlapIntervals(int[][] arr) {
        Arrays.sort(arr,(a,b)->a[1]-b[1]);
        int cnt=1; 
        int lastendtime=arr[0][1];
        for(int i=1;i<arr.length;i++){
            if(arr[i][0] >= lastendtime){
                cnt++;
                lastendtime=arr[i][1];
            }
        }
        return arr.length-cnt;
    }
}