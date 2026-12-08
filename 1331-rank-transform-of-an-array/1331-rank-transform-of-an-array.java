class Solution {
    public int[] arrayRankTransform(int[] arr) {
        HashMap<Integer,Integer> map = new HashMap<>();
        HashSet<Integer> set = new HashSet<>();       
        int[] x = arr.clone();
        Arrays.sort(x);
        int rank = 1;
        for(int i=0;i<x.length;i++){
           if(!set.contains(x[i])){
               map.put(x[i],rank);
               set.add(x[i]);
               rank++;
           }
        }
        int[] n = new int[arr.length];
        for(int i=0;i<arr.length;i++){
            n[i] = map.get(arr[i]);
        }
        return n;
    }
}