class Solution {
    public int minimumBuckets(String sb) {
        StringBuilder s = new StringBuilder(sb);
        s.insert(0, 'S'); 
        s.append('S');
        s.append('S');
        int count = 0; 
        int i = 0;
        while(i < s.length()-2){
            if(s.charAt(i) == 'H' && s.charAt(i+2) == 'H'){
                if(s.charAt(i+1) == '.'){
                count++;
                i += 2;
                }else{
                    return -1;
                }
            }
            else if(s.charAt(i) == 'H'){
                if(s.charAt(i-1) == '.' || s.charAt(i+1) == '.')count++;
                else return -1;
            }
            i++;
        }
        return count++;
    }
}