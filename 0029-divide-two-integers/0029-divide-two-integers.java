class Solution {
    public int divide(int dividend, int divisor) {
        if(dividend ==  divisor ) return 1;
        boolean sign=true; // positive
        if (dividend >= 0 && divisor < 0) sign = false; // negatibve
        if (dividend < 0 && divisor >= 0) sign = false;
        long n=Math.abs((long)dividend);
        long d= Math.abs((long)divisor);
        long ans=0;
        while(n>=d){
            int cnt=0;
            while(n >= d << (cnt+1))
                cnt++;
            ans+=1L<<cnt;
            n-=(d<<cnt);  
        }      
        if(ans >= 1L<<31 && sign == true) return Integer.MAX_VALUE;
        if(ans >= 1L<<31 && sign == false) return Integer.MIN_VALUE;
        return sign == true? (int)ans:(int)-ans;  
    }
}