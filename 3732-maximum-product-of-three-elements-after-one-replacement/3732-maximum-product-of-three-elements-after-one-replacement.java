class Solution {
    public long maxProduct(int[] nums) {
        int x = 0;
        int y = 0;
      for(int i=0;i<nums.length;i++){
        if(nums[i] < 0) nums[i] *= -1;
        if(x < nums[i]){
            y = x;
            x = nums[i];
         }else if(y < nums[i]){
            y = nums[i];
         }
      }
      return (long) x * y *100000;
    }
}