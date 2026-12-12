class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        for(int[] num : operations){
            int x = num[0];
            int y = num[1];
            int z = map.get(x);

            nums[z] = y;  
            map.remove(x);
            map.put(y, z);         
        }
        return nums;
    }
}