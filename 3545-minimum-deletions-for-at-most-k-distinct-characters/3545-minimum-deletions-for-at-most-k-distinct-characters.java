class Solution {
    public int minDeletion(String s, int k) {
       HashMap<Character,Integer> map = new HashMap<>(); 
       for(int i=0;i<s.length();i++){
        char ch = s.charAt(i);
        map.put(ch,map.getOrDefault(ch,0)+1);
       }
        if(map.size() > k){
            List<Integer> res = new ArrayList<>();
            for(char ch : map.keySet()){
                res.add(map.get(ch));
            }
            Collections.sort(res);
            int ans = 0;
            for(int j=0;j<res.size()-k;j++){
               ans += res.get(j);
            }
            return ans;
        }
        return 0;
    }
}