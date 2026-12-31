class Solution {
    public static double pow(double x, int n){
        if(n==0){
            return 1.0;
        }
        double half=pow(x,n/2);
        if(n%2==0)
            return half*half;
        return x*half*half;
    }
    public double myPow(double x, int n) {
        if(n==0) return 1.0;
        if(n==1) return x;
        int sign=1;
        if(n<0){
            sign=-1;
            n=n*(-1);
        }
        double ans=pow(x,n);
        if(sign == -1){
            return 1.0/ans;
        }
        return ans;

    }
}