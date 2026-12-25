class Solution {
    public int[] singleNumber(int[] nums) {
        long xor=0;
        for(int n : nums)
            xor^=n;
        long rightmostdifferentbit = (xor & xor -1)^xor;
        int b1=0;
        int b2 =0;
        for(int n: nums )
        {
            if((n& rightmostdifferentbit )>0)
                b1^=n;
            else 
                b2^=n;
        }
        return new int []{b1,b2};
            
    }
}