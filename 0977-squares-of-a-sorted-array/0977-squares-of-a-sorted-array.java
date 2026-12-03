class Solution {
    public int[] sortedSquares(int[] nums) {
        /*//Approach 1: Square every term and and sort using programming language's inbuilt function respectively
       int result[] = new int[nums.length];
       for(int i=0;i<nums.length;i++){
        result[i]=nums[i]*nums[i];
       }
       Arrays.sort(result);
       return result;*/
       //Approach 2: Two pointer approach
       int n = nums.length;
       int result[] = new int[n];
       int left=0;
       int right=n-1;
       for(int pos=n-1;pos>=0;pos--){
        if(Math.abs(nums[right])>Math.abs(nums[left])){
            result[pos]=nums[right]*nums[right];
            right--;
        }else{
            result[pos]=nums[left]*nums[left];
            left++;
        }
       }
       return result;
    }
}