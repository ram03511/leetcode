class Solution {
    public int kItemsWithMaximumSum(int numOnes, int numZeros, int numNegOnes, int k) {
       int temp = k;
       if(temp - numOnes <= 0)return k;
       else temp -= numOnes;
       if(temp - numZeros <= 0)return numOnes;
       else temp -= numZeros;
       if(temp - numNegOnes <= 0)return numOnes - temp;
       return 0;
    }
}