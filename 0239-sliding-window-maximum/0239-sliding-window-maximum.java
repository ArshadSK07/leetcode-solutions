class data{
    int ele;
    int idx;
    data(int e,int i){
        this.ele=e;
        this.idx=i;
    }
}

class Solution {
    public int[] maxSlidingWindow(int[] arr, int k) {
        PriorityQueue<data> pq=new PriorityQueue<>((d1,d2) -> d2.ele-d1.ele);
        // ArrayList<Integer> ans = new ArrayList<>();
        int [] ans = new int[arr.length-k+1];
        int idx=0;
        for(int i=0;i<k;i++){
            pq.offer(new data(arr[i],i));
        }
        // ans.add(pq.peek().ele);
        ans[idx++]=pq.peek().ele;
        for(int i=k;i<arr.length;i++){
            pq.offer(new data(arr[i],i));
            int l=i-k+1;
            int r=i;
            while(pq.isEmpty()==false && pq.peek().idx < l)
                pq.poll();
            if(pq.peek().idx >=l){
                // ans.add(pq.peek().ele);
                ans[idx++]=pq.peek().ele;
            }
        }
        return ans;
    }
}