
class Solution {
    public int[] maxSlidingWindow(int[] arr, int k) {
        PriorityQueue<int []> pq= new PriorityQueue<>((a,b)->b[0]-a[0]);
        int [] ans = new int[arr.length-k+1];
        int idx=0;
        for(int i=0;i<k;i++)
            pq.offer(new int[]{arr[i],i});
        ans[idx++]=pq.peek()[0];
        for(int i=k;i<arr.length;i++){
            int l=i-k+1;
            pq.offer(new int[]{arr[i],i});
            while(pq.isEmpty()==false && pq.peek()[1]<l)
                pq.poll();
            ans[idx++]=pq.peek()[0];
        }
        return ans;
    }
}