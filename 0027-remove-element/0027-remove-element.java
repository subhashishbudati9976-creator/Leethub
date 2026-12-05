class Solution {
    public int removeElement(int[] nums, int val) {
        int n=nums.length;
        int p1=0;
        int p2=0;
        for(int i=0;i<=n-1;i++){
            if(nums[i]!=val){
                nums[p1]=nums[i];
                p1++;
            }
        }
        return p1;
    }
}