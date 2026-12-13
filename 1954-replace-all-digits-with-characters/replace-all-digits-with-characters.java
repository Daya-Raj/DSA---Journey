class Solution {
    public String replaceDigits(String s) {
        int n = s.length();
        String an = "";
        for(int i=0;i<n;i+=1){
            if(i%2==0){
                an+=s.charAt(i);
            }
            else{
                char newch = shift(s.charAt(i-1),s.charAt(i));
                an+=newch;
            }
        }
        return an;
    }
    public char shift(char c,char d){
        char ans = (char)(c+(d-'0'));
        return ans;
    }
}