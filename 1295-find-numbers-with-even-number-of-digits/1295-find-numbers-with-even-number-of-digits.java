class Solution {
    public int findNumbers(int[] nums) {
        int even=0;
        //Aproach 1: Use count variable and increase it to do modulo 2 to find the answer
        for(int i=0;i<nums.length;i++){
            int count=0;
            int n=nums[i];
            while(n!=0){
                n/=10;
                count++;
            }
            if(count%2==0){
                even++;
            }
        }
        return even;
    }
}