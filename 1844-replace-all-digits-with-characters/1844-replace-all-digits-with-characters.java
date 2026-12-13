class Solution {
    public String replaceDigits(String s) {
    StringBuilder sb = new StringBuilder();
    for(int i=0;i<s.length();i++){
        char c = s.charAt(i);
        if(i % 2 == 0)sb.append(c);
        else{
            int x = c-'0';
            int y = s.charAt(i-1)+x;
            char z = (char)y;
            sb.append(z);
        }
     }
     return sb.toString();
    }
}