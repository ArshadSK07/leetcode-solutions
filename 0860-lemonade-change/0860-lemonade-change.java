class Solution {
    public boolean lemonadeChange(int[] bills) {
        int five=0,ten=0;
        for(int n : bills){
            if(n==5)
                five++;
            else if(n==10){
                if(five >=1){
                    ten++;
                    five--;
                }else{
                    return false;
                }
            }else{
                if(ten>=1 && five >=1){
                    ten--;
                    five--;
                }else if(five>=3){
                    five-=3;
                }else{
                    return false;
                }
            }
        }
        return true;
    }
}