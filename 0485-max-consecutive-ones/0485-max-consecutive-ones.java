class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int count=0;
        int max=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==1){
                count+=1;
                max=Math.max(max,count);
            }else{
                count =0;
                max=Math.max(max,count);
            }
        }
        return Math.max(max,count);
    }
}
//This is my first ever dsa question i have ever solved on my own by understanding the concept alone, i am very grateful all testcases passed respectively