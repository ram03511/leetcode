class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder(s);
        for (String str : words) {
            int index = sb.indexOf(str);
            if (sb.indexOf(str) == 0){
                sb.delete(index, index + str.length());
            }else break;
        }
        if(sb.length() == 0)return true;
        return false;
    }
}