class Solution {
    public int[] sortedSquares(int[] nums) {
        //Approach 1: Square every term and and sort using programming language's inbuilt function respectively
       int result[] = new int[nums.length];
       for(int i=0;i<nums.length;i++){
        result[i]=nums[i]*nums[i];
       }
       Arrays.sort(result);
       return result;
    }
}