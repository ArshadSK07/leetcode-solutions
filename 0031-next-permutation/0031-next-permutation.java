class Solution {
    public void reverse(int [] arr , int l,int h){
        while(l < h){
            arr[l]=arr[l]+arr[h]-(arr[h]=arr[l]);
            l++;
            h--;
        }
    }
    public void nextPermutation(int[] arr) {
        int n=arr.length;
        int ind=-1;
        for(int i=n-2;i>=0;i--){
            if(arr[i] < arr[i+1]){
                ind=i;
                break;
            }
        }
        if(ind == -1){
            reverse(arr,0,n-1);
            return;
        }
        for(int i=n-1;i>=0;i--){
            if(arr[i] > arr[ind]){
                arr[i]=arr[i]+arr[ind]-(arr[ind]=arr[i]);
                break;
            }
        }
        reverse(arr,ind+1,n-1);

    }
}