class Solution {
    public String replaceDigits(String s) {
        char [] str = s.toCharArray();
        for(int i=0;i<str.length;i++){
            if(str[i] >='0' && str[i]<='9'){
                str[i] = (char) (str[i-1] + (str[i] - '0'));
            }
        }
        return new String(str);
    }
}