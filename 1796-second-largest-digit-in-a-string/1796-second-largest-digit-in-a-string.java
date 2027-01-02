class Solution {
    public int secondHighest(String s) {
        HashSet<Integer> set = new HashSet<>();
        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            if (Character.isDigit(c)){
                int num = Character.getNumericValue(c);
                set.add(num);
            }
        }
        List<Integer> list = new ArrayList<>(set);
        Collections.sort(list);    
        
        if(list.size() < 2)return -1;
        return list.get(list.size()-2);
    }
}