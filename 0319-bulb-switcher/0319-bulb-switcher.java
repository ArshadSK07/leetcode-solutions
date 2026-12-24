class Solution {
    public int bulbSwitch(int n) {
        // boolean bulb [] = new boolean[n];
        // for(int i=1;i<=n;i++){
        //     for(int j=i-1;j<n;j+=i){
        //         bulb[j]=bulb[j]==true?false:true;
        //     }
        // }
        // int cnt=0;
        // for(int i=0;i<n;i++){
        //     if(bulb[i]) cnt++;
        // }
        // return cnt;
        return (int )Math.sqrt(n);
    }
}