class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> map = new HashMap<>();
        for(int i=0;i<arr.length;i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        List<String> res = new ArrayList<>();
        for(String c : arr){
            if(map.get(c) == 1)res.add(c);
        }
        if(res.size() >= k)return res.get(k-1);
        return "";
    }
}